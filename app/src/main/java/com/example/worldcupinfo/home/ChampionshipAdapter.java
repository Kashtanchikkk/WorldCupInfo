package com.example.worldcupinfo.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.Championship;

import java.util.List;

public class ChampionshipAdapter extends RecyclerView.Adapter<ChampionshipAdapter.ViewHolder> {

    private List<Championship> championships;

    public ChampionshipAdapter(List<Championship> championships) {
        this.championships = championships;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_championship, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Championship c = championships.get(position);
        holder.tvYear.setText("Год: " + c.year);
        holder.tvHost.setText("Страна-хозяйка: " + c.hostCountry);
        holder.tvWinner.setText("Победитель: " + c.winner);
        holder.tvFinalMatch.setText("Финал: " + c.finalMatch);
    }

    @Override
    public int getItemCount() {
        return championships.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvYear, tvHost, tvWinner, tvFinalMatch;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvYear = itemView.findViewById(R.id.tvYear);
            tvHost = itemView.findViewById(R.id.tvHost);
            tvWinner = itemView.findViewById(R.id.tvWinner);
            tvFinalMatch = itemView.findViewById(R.id.tvFinalMatch);
        }
    }
}
