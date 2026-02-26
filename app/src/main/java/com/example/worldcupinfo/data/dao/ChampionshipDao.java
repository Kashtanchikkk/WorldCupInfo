package com.example.worldcupinfo.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.lifecycle.LiveData;

import com.example.worldcupinfo.data.model.Championship;

import java.util.List;

@Dao
public interface ChampionshipDao {

    @Query("SELECT * FROM championships ORDER BY year DESC")
    LiveData<List<Championship>> getAllChampionships();

    @Query("SELECT * FROM championships ORDER BY year DESC")
    List<Championship> getAllChampionshipsSync();

    @Query("SELECT * FROM championships WHERE id = :id LIMIT 1")
    Championship getChampionshipById(int id);

    @Query("SELECT * FROM championships WHERE year = :year LIMIT 1")
    Championship getChampionshipByYear(int year);

    @Insert
    void insertAll(List<Championship> championships);

    @Insert
    void insert(Championship championship);

    @Query("DELETE FROM championships")
    void deleteAll();

    @Delete
    void deleteChampionship(Championship championship);

    @Update
    void updateChampionship(Championship championship);
}