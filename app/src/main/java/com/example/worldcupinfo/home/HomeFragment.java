package com.example.worldcupinfo.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.databinding.FragmentHomeBinding;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private ChampionshipAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);

        binding.rvChampionships.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Championship> championships = AppDatabase
                .getInstance(requireContext())
                .championshipDao()
                .getAllChampionships();

        adapter = new ChampionshipAdapter(championships);
        binding.rvChampionships.setAdapter(adapter);

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
