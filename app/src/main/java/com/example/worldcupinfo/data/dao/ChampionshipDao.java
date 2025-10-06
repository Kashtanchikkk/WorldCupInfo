package com.example.worldcupinfo.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.worldcupinfo.data.model.Championship;

import java.util.List;

@Dao
public interface ChampionshipDao {

    @Query("SELECT * FROM championships ORDER BY year DESC")
    List<Championship> getAllChampionships();

    @Insert
    void insert(Championship championship);

    @Query("DELETE FROM championships")
    void deleteAll();
}
