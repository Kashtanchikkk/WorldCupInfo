package com.example.worldcupinfo.home;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.databinding.FragmentHomeBinding;
import com.example.worldcupinfo.repository.UserRepository;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private ChampionshipAdapter adapter;
    private UserRepository userRepository;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        userRepository = new UserRepository(requireContext());

        // Устанавливаем заголовок для Action Bar
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setTitle("Главная");
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            }
        }

        binding.rvChampionships.setLayoutManager(new LinearLayoutManager(getContext()));

        loadChampionships();

        return binding.getRoot();
    }

    private void loadChampionships() {
        binding.progressBar.setVisibility(View.VISIBLE);

        new Thread(() -> {
            try {
                List<Championship> championships = AppDatabase
                        .getInstance(requireContext())
                        .championshipDao()
                        .getAllChampionships();

                Log.d("HOME_FRAGMENT", "Loaded championships: " + championships.size());

                // Сортируем по году (по убыванию, чтобы последние были первыми)
                championships.sort((a, b) -> b.getYear() - a.getYear());

                requireActivity().runOnUiThread(() -> {
                    binding.progressBar.setVisibility(View.GONE);

                    if (championships.isEmpty()) {
                        binding.tvEmpty.setVisibility(View.VISIBLE);
                        binding.rvChampionships.setVisibility(View.GONE);
                    } else {
                        binding.tvEmpty.setVisibility(View.GONE);
                        binding.rvChampionships.setVisibility(View.VISIBLE);
                        adapter = new ChampionshipAdapter(championships);
                        binding.rvChampionships.setAdapter(adapter);
                    }
                });
            } catch (Exception e) {
                Log.e("HOME_FRAGMENT", "Error loading championships: " + e.getMessage());
                requireActivity().runOnUiThread(() -> {
                    binding.progressBar.setVisibility(View.GONE);
                    binding.tvEmpty.setText("Ошибка загрузки данных");
                    binding.tvEmpty.setVisibility(View.VISIBLE);
                });
            }
        }).start();
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        inflater.inflate(R.menu.main_menu, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            // Выход из системы
            userRepository.logout();
            Navigation.findNavController(binding.getRoot())
                    .navigate(R.id.action_homeFragment_to_loginFragment);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}