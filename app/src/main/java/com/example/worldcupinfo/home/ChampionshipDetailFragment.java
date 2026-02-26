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

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.ChampionshipViewModel;
import com.example.worldcupinfo.data.model.Group;
import com.example.worldcupinfo.data.model.Team;
import com.example.worldcupinfo.databinding.FragmentChampionshipDetailBinding;
import com.example.worldcupinfo.repository.UserRepository;

public class ChampionshipDetailFragment extends Fragment {

    private FragmentChampionshipDetailBinding binding;
    private UserRepository userRepository;
    private ChampionshipViewModel viewModel;

    private int championshipId;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
        championshipId = getArguments() != null ? getArguments().getInt("championshipId", 0) : 0;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentChampionshipDetailBinding.inflate(inflater, container, false);
        userRepository = new UserRepository(requireContext());

        // Инициализация ViewModel
        viewModel = new ViewModelProvider(requireActivity()).get(ChampionshipViewModel.class);

        // Настройка Action Bar
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setTitle("Детали чемпионата");
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Наблюдаем за выбранным чемпионатом через LiveData
        loadChampionship(championshipId);

        return binding.getRoot();
    }

    private void loadChampionship(int id) {
        if (id == 0) return;

        // Так как getChampionshipById возвращает объект, а не LiveData,
        // мы используем отдельный поток через executor внутри ViewModel
        new Thread(() -> {
            Championship championship = viewModel.getChampionshipById(id);
            if (championship != null && getActivity() != null) {
                getActivity().runOnUiThread(() -> displayChampionshipData(championship));
            }
        }).start();
    }

    private void displayChampionshipData(Championship championship) {
        if (binding == null) return;

        binding.tvYear.setText("Чемпионат мира " + championship.getYear());
        binding.tvHost.setText("Страна-хозяйка: " + championship.getHostCountry());
        binding.tvWinner.setText("Победитель: " + championship.getWinner());
        binding.tvDescription.setText(championship.getDescription());

        // Отображаем группы
        if (championship.getGroups() != null && !championship.getGroups().isEmpty()) {
            StringBuilder groupsText = new StringBuilder("Групповой этап:\n───────────────\n");
            for (Group group : championship.getGroups()) {
                groupsText.append("\n").append(group.getName()).append("\n");
                for (Team team : group.getTeams()) {
                    groupsText.append(team.getCountry())
                            .append(" — ")
                            .append(team.getPoints())
                            .append(" очк")
                            .append(getPointsEnding(team.getPoints()))
                            .append("\n");
                }
            }
            binding.tvGroups.setText(groupsText.toString());
        } else {
            binding.tvGroups.setText("Информация о группах не найдена.");
        }

        // Отображаем плей-офф
        if (championship.getPlayoffStage() != null) {
            StringBuilder playoffText = new StringBuilder("Плей-офф:\n──────────\n");

            if (championship.getPlayoffStage().roundOf16 != null &&
                    !championship.getPlayoffStage().roundOf16.isEmpty()) {
                playoffText.append("1/8 финала:\n");
                for (String match : championship.getPlayoffStage().roundOf16) {
                    playoffText.append("• ").append(match).append("\n");
                }
                playoffText.append("\n");
            }

            if (championship.getPlayoffStage().quarterFinals != null &&
                    !championship.getPlayoffStage().quarterFinals.isEmpty()) {
                playoffText.append("1/4 финала:\n");
                for (String match : championship.getPlayoffStage().quarterFinals) {
                    playoffText.append("• ").append(match).append("\n");
                }
                playoffText.append("\n");
            }

            if (championship.getPlayoffStage().semiFinals != null &&
                    !championship.getPlayoffStage().semiFinals.isEmpty()) {
                playoffText.append("1/2 финала:\n");
                for (String match : championship.getPlayoffStage().semiFinals) {
                    playoffText.append("• ").append(match).append("\n");
                }
                playoffText.append("\n");
            }

            if (championship.getPlayoffStage().finalMatch != null &&
                    !championship.getPlayoffStage().finalMatch.isEmpty()) {
                playoffText.append("Финал:\n");
                playoffText.append("• ").append(championship.getPlayoffStage().finalMatch);
            }

            binding.tvPlayoff.setText(playoffText.toString());
        } else {
            binding.tvPlayoff.setText("Информация о плей-офф не найдена.");
        }
    }

    private String getPointsEnding(int points) {
        if (points == 1) return "о";
        if (points >= 2 && points <= 4) return "а";
        return "ов";
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        inflater.inflate(R.menu.main_menu, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            userRepository.logout();
            if (binding != null) {
                Navigation.findNavController(binding.getRoot())
                        .navigate(R.id.action_championshipDetailFragment_to_loginFragment);
            }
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
