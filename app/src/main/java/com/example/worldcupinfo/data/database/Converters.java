package com.example.worldcupinfo.data.database;

import androidx.room.TypeConverter;

import com.example.worldcupinfo.data.model.Group;
import com.example.worldcupinfo.data.model.PlayoffStage;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class Converters {
    private static final Gson gson = new Gson();

    @TypeConverter
    public static String fromGroups(List<Group> groups) {
        return gson.toJson(groups);
    }

    @TypeConverter
    public static List<Group> toGroups(String json) {
        Type type = new TypeToken<List<Group>>(){}.getType();
        return gson.fromJson(json, type);
    }

    @TypeConverter
    public static String fromPlayoff(PlayoffStage playoffStage) {
        return gson.toJson(playoffStage);
    }

    @TypeConverter
    public static PlayoffStage toPlayoff(String json) {
        return gson.fromJson(json, PlayoffStage.class);
    }
}
