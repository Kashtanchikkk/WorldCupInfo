package com.example.worldcupinfo.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "championships")
public class Championship {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int year;
    private String hostCountry;
    private String winner;
    private String finalMatch;
    private String description;
    private String groupsStage;
    private String playoffStage;

    public Championship(int year, String hostCountry, String winner, String finalMatch, String description, String groupsStage, String playoffStage) {
        this.year = year;
        this.hostCountry = hostCountry;
        this.winner = winner;
        this.finalMatch = finalMatch;
        this.description = description;
        this.groupsStage = groupsStage;
        this.playoffStage = playoffStage;
    }

    public int getId() { return id; }
    public int getYear() { return year; }
    public String getHostCountry() { return hostCountry; }
    public String getWinner() { return winner; }
    public String getFinalMatch() { return finalMatch; }
    public String getDescription() { return description; }
    public String getGroupsStage() { return groupsStage; }
    public String getPlayoffStage() { return playoffStage; }

    public void setId(int id) { this.id = id; }
    public void setYear(int year) { this.year = year; }
    public void setHostCountry(String hostCountry) { this.hostCountry = hostCountry; }
    public void setWinner(String winner) { this.winner = winner; }
    public void setFinalMatch(String finalMatch) { this.finalMatch = finalMatch; }
    public void setDescription(String description) { this.description = description; }
    public void setGroupsStage(String groupsStage) { this.groupsStage = groupsStage; }
    public void setPlayoffStage(String playoffStage) { this.playoffStage = playoffStage; }
}