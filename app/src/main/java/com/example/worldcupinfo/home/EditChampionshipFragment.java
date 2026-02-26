package com.example.worldcupinfo.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.ChampionshipViewModel;
import com.example.worldcupinfo.databinding.FragmentEditChampionshipBinding;

public class EditChampionshipFragment extends Fragment {

    private FragmentEditChampionshipBinding binding;
    private ChampionshipViewModel viewModel;
    private Championship championship;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentEditChampionshipBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(requireActivity()).get(ChampionshipViewModel.class);

        // Настройка Action Bar
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setTitle("Редактировать чемпионат");
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        int championshipId = getArguments().getInt("championshipId", 0);

        // Загружаем данные чемпионата
        loadChampionship(championshipId);

        binding.btnUpdate.setOnClickListener(v -> updateChampionship());

        return binding.getRoot();
    }

    private void loadChampionship(int championshipId) {
        // Загружаем в отдельном потоке, так как это не LiveData
        new Thread(() -> {
            championship = viewModel.getChampionshipById(championshipId);
            if (championship != null && getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    binding.etYear.setText(String.valueOf(championship.getYear()));
                    binding.etHostCountry.setText(championship.getHostCountry());
                    binding.etWinner.setText(championship.getWinner());
                    binding.etFinalMatch.setText(championship.getFinalMatch());
                    binding.etDescription.setText(championship.getDescription());
                });
            }
        }).start();
    }

    private void updateChampionship() {
        String yearStr = binding.etYear.getText().toString().trim();
        String hostCountry = binding.etHostCountry.getText().toString().trim();
        String winner = binding.etWinner.getText().toString().trim();
        String finalMatch = binding.etFinalMatch.getText().toString().trim();
        String description = binding.etDescription.getText().toString().trim();

        if (yearStr.isEmpty() || hostCountry.isEmpty() || winner.isEmpty() || finalMatch.isEmpty()) {
            Toast.makeText(getContext(), "Заполните обязательные поля", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int year = Integer.parseInt(yearStr);

            // Обновляем данные чемпионата
            championship.setYear(year);
            championship.setHostCountry(hostCountry);
            championship.setWinner(winner);
            championship.setFinalMatch(finalMatch);
            championship.setDescription(description);

            // Сохраняем через ViewModel
            viewModel.updateChampionship(championship);

            Toast.makeText(getContext(), "Чемпионат обновлен", Toast.LENGTH_SHORT).show();
            requireActivity().onBackPressed();

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Введите корректный год", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}