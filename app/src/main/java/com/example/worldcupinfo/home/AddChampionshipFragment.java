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

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.databinding.FragmentAddChampionshipBinding;

public class AddChampionshipFragment extends Fragment {

    private FragmentAddChampionshipBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentAddChampionshipBinding.inflate(inflater, container, false);

        // Настройка Action Bar
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setTitle("Добавить чемпионат");
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        binding.btnSave.setOnClickListener(v -> saveChampionship());

        return binding.getRoot();
    }

    private void saveChampionship() {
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

            new Thread(() -> {
                // Проверяем, существует ли чемпионат с таким годом
                Championship existing = AppDatabase.getInstance(requireContext())
                        .championshipDao()
                        .getChampionshipByYear(year);

                if (existing != null) {
                    requireActivity().runOnUiThread(() ->
                            Toast.makeText(getContext(), "Чемпионат за " + year + " год уже существует", Toast.LENGTH_SHORT).show()
                    );
                    return;
                }

                // Создаем новый чемпионат
                Championship championship = new Championship(year, hostCountry, winner, finalMatch, description);

                // Сохраняем в базу данных
                AppDatabase.getInstance(requireContext())
                        .championshipDao()
                        .insertAll(java.util.Arrays.asList(championship));

                requireActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Чемпионат добавлен", Toast.LENGTH_SHORT).show();
                    requireActivity().onBackPressed();
                });
            }).start();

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