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
import androidx.navigation.Navigation;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.Group;
import com.example.worldcupinfo.data.model.Team;
import com.example.worldcupinfo.databinding.FragmentChampionshipDetailBinding;
import com.example.worldcupinfo.repository.UserRepository;

public class ChampionshipDetailFragment extends Fragment {

    private FragmentChampionshipDetailBinding binding;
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

        binding = FragmentChampionshipDetailBinding.inflate(inflater, container, false);
        userRepository = new UserRepository(requireContext());

        // Устанавливаем заголовок для Action Bar
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setTitle("Детали чемпионата");
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        int championshipId = getArguments().getInt("championshipId", 0);

        // Загружаем данные в отдельном потоке
        new Thread(() -> {
            Championship championship = AppDatabase.getInstance(requireContext())
                    .championshipDao()
                    .getChampionshipById(championshipId);

            requireActivity().runOnUiThread(() -> {
                if (championship != null) {
                    displayChampionshipData(championship);
                }
            });
        }).start();

        return binding.getRoot();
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
                    .navigate(R.id.action_championshipDetailFragment_to_loginFragment);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void displayChampionshipData(Championship championship) {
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
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}