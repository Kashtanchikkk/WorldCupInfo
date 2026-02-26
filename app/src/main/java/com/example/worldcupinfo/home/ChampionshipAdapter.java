package com.example.worldcupinfo.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.ChampionshipViewModel;
import com.example.worldcupinfo.databinding.ItemChampionshipBinding;

import java.util.List;

public class ChampionshipAdapter extends RecyclerView.Adapter<ChampionshipAdapter.ViewHolder> {

    private List<Championship> championships;
    private final boolean isAdmin;
    private ChampionshipViewModel viewModel;

    public ChampionshipAdapter(List<Championship> championships, boolean isAdmin, ChampionshipViewModel viewModel) {
        this.championships = championships;
        this.isAdmin = isAdmin;
        this.viewModel = viewModel;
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

        // Показываем кнопки редактирования/удаления только для администратора
        if (isAdmin) {
            holder.binding.btnEdit.setVisibility(View.VISIBLE);
            holder.binding.btnDelete.setVisibility(View.VISIBLE);

            final int championshipId = item.getId();

            holder.binding.btnEdit.setOnClickListener(v -> {
                // Переход к редактированию чемпионата
                Bundle bundle = new Bundle();
                bundle.putInt("championshipId", championshipId);
                Navigation.findNavController(v).navigate(
                        R.id.action_homeFragment_to_editChampionshipFragment,
                        bundle
                );
            });

            holder.binding.btnDelete.setOnClickListener(v -> {
                // Удаление чемпионата через ViewModel
                viewModel.deleteChampionship(item);
                Toast.makeText(v.getContext(), "Чемпионат удален", Toast.LENGTH_SHORT).show();
            });
        } else {
            holder.binding.btnEdit.setVisibility(View.GONE);
            holder.binding.btnDelete.setVisibility(View.GONE);
        }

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
        return championships != null ? championships.size() : 0;
    }

    public void updateData(List<Championship> newChampionships) {
        this.championships = newChampionships;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemChampionshipBinding binding;

        public ViewHolder(ItemChampionshipBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}