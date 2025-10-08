package com.example.worldcupinfo.data.model;

import java.util.List;

public class ChampionshipDetail {
    private int year;
    private List<Group> groups;
    private String playoffStage;

    public int getYear() {
        return year;
    }

    public List<Group> getGroups() {
        return groups;
    }

    public String getPlayoffStage() {
        return playoffStage;
    }
}
