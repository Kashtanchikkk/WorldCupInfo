package com.example.worldcupinfo.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.worldcupinfo.data.database.Converters;

import java.util.List;

@Entity(tableName = "championships")
public class Championship {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int year;
    private String hostCountry;
    private String winner;
    private String finalMatch;
    private String description;

    @TypeConverters({Converters.class})
    private List<Group> groups;

    @TypeConverters({Converters.class})
    private PlayoffStage playoffStage;

    // Конструктор по умолчанию для Gson
    @Ignore
    public Championship() {
    }

    public Championship(int year, String hostCountry, String winner, String finalMatch, String description) {
        this.year = year;
        this.hostCountry = hostCountry;
        this.winner = winner;
        this.finalMatch = finalMatch;
        this.description = description;
    }

    // Геттеры
    public int getId() { return id; }
    public int getYear() { return year; }
    public String getHostCountry() { return hostCountry; }
    public String getWinner() { return winner; }
    public String getFinalMatch() { return finalMatch; }
    public String getDescription() { return description; }
    public List<Group> getGroups() { return groups; }
    public PlayoffStage getPlayoffStage() { return playoffStage; }

    // Сеттеры
    public void setId(int id) { this.id = id; }
    public void setYear(int year) { this.year = year; }
    public void setHostCountry(String hostCountry) { this.hostCountry = hostCountry; }
    public void setWinner(String winner) { this.winner = winner; }
    public void setFinalMatch(String finalMatch) { this.finalMatch = finalMatch; }
    public void setDescription(String description) { this.description = description; }
    public void setGroups(List<Group> groups) { this.groups = groups; }
    public void setPlayoffStage(PlayoffStage playoffStage) { this.playoffStage = playoffStage; }
}