package com.example.worldcupinfo.data.model;

import java.util.List;

public class ChampionshipDetail {
    private int year;
    private List<Group> groups;
    private PlayoffStage playoffStage;

    public int getYear() {
        return year;
    }

    public List<Group> getGroups() {
        return groups;
    }

    public PlayoffStage getPlayoffStage() {
        return playoffStage;
    }
}
