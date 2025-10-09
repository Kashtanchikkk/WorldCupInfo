package com.example.worldcupinfo.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.databinding.ItemChampionshipBinding;

import java.util.List;

public class ChampionshipAdapter extends RecyclerView.Adapter<ChampionshipAdapter.ViewHolder> {

    private final List<Championship> championships;

    public ChampionshipAdapter(List<Championship> championships) {
        this.championships = championships;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemChampionshipBinding binding = ItemChampionshipBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Championship item = championships.get(position);
        holder.binding.tvYear.setText("ЧМ " + item.getYear());
        holder.binding.tvHost.setText("Страна: " + item.getHostCountry());
        holder.binding.tvWinner.setText("Победитель: " + item.getWinner());

        holder.itemView.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt("championshipId", item.getId());

            Navigation.findNavController(v).navigate(
                    R.id.action_homeFragment_to_championshipDetailFragment,
                    bundle
            );
        });
    }

    @Override
    public int getItemCount() {
        return championships.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemChampionshipBinding binding;

        public ViewHolder(ItemChampionshipBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
