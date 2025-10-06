package com.example.worldcupinfo.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "championships")
public class Championship {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public int year;
    public String hostCountry;
    public String winner;
    public String finalMatch;
    public String description;

    public Championship(int year, String hostCountry, String winner, String finalMatch, String description) {
        this.year = year;
        this.hostCountry = hostCountry;
        this.winner = winner;
        this.finalMatch = finalMatch;
        this.description = description;
    }
}
