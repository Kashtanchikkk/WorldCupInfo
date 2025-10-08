package com.example.worldcupinfo.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.ChampionshipDetail;
import com.example.worldcupinfo.data.model.Group;
import com.example.worldcupinfo.data.model.Team;
import com.example.worldcupinfo.databinding.FragmentChampionshipDetailBinding;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;

public class ChampionshipDetailFragment extends Fragment {

    private FragmentChampionshipDetailBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentChampionshipDetailBinding.inflate(inflater, container, false);

        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                activity.getSupportActionBar().setTitle("Детали чемпионата");
            }
        }

        int championshipId = getArguments().getInt("championshipId", 0);

        Championship championship = AppDatabase.getInstance(requireContext())
                .championshipDao()
                .getChampionshipById(championshipId);

        ChampionshipDetail detail = loadDetailsFromJson(championship.getYear());

        if (championship != null) {
            binding.tvYear.setText("Чемпионат мира " + championship.getYear());
            binding.tvHost.setText("Страна-хозяйка: " + championship.getHostCountry());
            binding.tvWinner.setText("Победитель: " + championship.getWinner());
            binding.tvDescription.setText(championship.getDescription());

            if (detail != null) {
                StringBuilder groupsText = new StringBuilder("Групповой этап:\n───────────────\n");
                for (Group group : detail.getGroups()) {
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
                binding.tvPlayoff.setText("Плей-офф:\n──────────\n" + detail.getPlayoffStage());
            } else {
                binding.tvGroups.setText("Информация о стадиях не найдена.");
                binding.tvPlayoff.setText("");
            }
        }

        return binding.getRoot();
    }


    private ChampionshipDetail loadDetailsFromJson(int year) {
        try (InputStream is = requireContext().getAssets().open("worldcup_details.json")) {
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            String json = new String(buffer, "UTF-8");

            Gson gson = new Gson();
            ChampionshipDetail[] details = gson.fromJson(json, ChampionshipDetail[].class);

            for (ChampionshipDetail d : details) {
                if (d.getYear() == year) {
                    return d;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private String getPointsEnding(int points) {
        if (points == 1) return "о";
        if (points >= 2 && points <= 4) return "а";
        return "ов";
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (requireActivity() instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) requireActivity();
            if (activity.getSupportActionBar() != null) {
                activity.getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            }
        }
        binding = null;
    }
}

