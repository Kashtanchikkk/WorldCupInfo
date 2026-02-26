package com.example.worldcupinfo.home;

import android.os.Bundle;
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
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.ChampionshipViewModel;
import com.example.worldcupinfo.databinding.FragmentHomeBinding;
import com.example.worldcupinfo.repository.UserRepository;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private ChampionshipAdapter adapter;
    private UserRepository userRepository;
    private boolean isAdmin = false;
    private ChampionshipViewModel viewModel;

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
        isAdmin = userRepository.isAdmin();

        // Инициализация ViewModel
        viewModel = new ViewModelProvider(this).get(ChampionshipViewModel.class);

        // Устанавливаем заголовок для Action Bar
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setTitle("Главная");
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            }
        }

        // Показываем FAB только для администратора
        if (isAdmin) {
            binding.fabAddChampionship.setVisibility(View.VISIBLE);
            binding.fabAddChampionship.setOnClickListener(v -> {
                // Переход к добавлению нового чемпионата
                Navigation.findNavController(v).navigate(R.id.action_homeFragment_to_addChampionshipFragment);
            });
        } else {
            binding.fabAddChampionship.setVisibility(View.GONE);
        }

        binding.rvChampionships.setLayoutManager(new LinearLayoutManager(getContext()));

        // Наблюдаем за изменениями в базе данных
        viewModel.getAllChampionships().observe(getViewLifecycleOwner(), this::updateChampionshipsList);

        return binding.getRoot();
    }

    private void updateChampionshipsList(List<Championship> championships) {
        if (binding == null) return;

        binding.progressBar.setVisibility(View.GONE);

        if (championships == null || championships.isEmpty()) {
            binding.tvEmpty.setVisibility(View.VISIBLE);
            binding.rvChampionships.setVisibility(View.GONE);
        } else {
            binding.tvEmpty.setVisibility(View.GONE);
            binding.rvChampionships.setVisibility(View.VISIBLE);

            if (adapter == null) {
                adapter = new ChampionshipAdapter(championships, isAdmin, viewModel);
                binding.rvChampionships.setAdapter(adapter);
            } else {
                adapter.updateData(championships);
            }
        }
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        // Для администратора показываем специальное меню, для обычных пользователей - обычное
        if (isAdmin) {
            inflater.inflate(R.menu.admin_menu, menu);
        } else {
            inflater.inflate(R.menu.main_menu, menu);
        }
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
        } else if (item.getItemId() == R.id.action_add_championship) {
            // Добавление нового чемпионата
            Navigation.findNavController(binding.getRoot())
                    .navigate(R.id.action_homeFragment_to_addChampionshipFragment);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        adapter = null;
    }
}