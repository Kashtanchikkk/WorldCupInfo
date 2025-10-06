package com.example.worldcupinfo.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.worldcupinfo.data.dao.UserDao;
import com.example.worldcupinfo.data.dao.ChampionshipDao;
import com.example.worldcupinfo.data.model.User;
import com.example.worldcupinfo.data.model.Championship;

@Database(entities = {User.class, Championship.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract UserDao userDao();
    public abstract ChampionshipDao championshipDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "worldcup_db"
                    )
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();

            new Thread(() -> {

                // Добавляем несколько чемпионатов, если их нет
                if (instance.championshipDao().getAllChampionships().isEmpty()) {
                    instance.championshipDao().insert(new Championship(
                            1930, "Уругвай", "Уругвай", "Уругвай 4–2 Аргентина",
                            "Первый чемпионат мира по футболу прошёл в Уругвае."
                    ));
                    instance.championshipDao().insert(new Championship(
                            1934, "Италия", "Италия", "Италия 2–1 Чехословакия",
                            "Чемпионат мира 1934 года завершился победой Италии."
                    ));
                    instance.championshipDao().insert(new Championship(
                            1938, "Франция", "Италия", "Италия 4–2 Венгрия",
                            "Чемпионат мира 1938 года в Франции выиграла Италия."
                    ));
                    instance.championshipDao().insert(new Championship(
                            2018, "Россия", "Франция", "Франция 4–2 Хорватия",
                            "Чемпионат мира 2018 года прошёл в России и завершился победой Франции."
                    ));
                }
            }).start();

        }
        return instance;
    }
}
