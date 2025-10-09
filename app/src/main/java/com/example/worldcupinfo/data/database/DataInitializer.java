package com.example.worldcupinfo.data.database;

import android.content.Context;
import android.util.Log;

import com.example.worldcupinfo.data.model.Championship;
import com.example.worldcupinfo.data.model.ChampionshipDetail;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class DataInitializer {

    public static void initializeData(Context context) {
        new Thread(() -> {
            try {
                AppDatabase db = AppDatabase.getInstance(context);

                // Проверяем, есть ли уже данные в базе
                int count = db.championshipDao().getAllChampionships().size();
                Log.d("DATA_INIT", "Current championships in DB: " + count);

                if (count == 0) {
                    Log.d("DATA_INIT", "No data found, initializing...");

                    // Очищаем старые данные
                    db.championshipDao().deleteAll();

                    // Загружаем данные из JSON
                    List<ChampionshipDetail> details = loadDetailsFromJson(context);
                    Log.d("DATA_INIT", "Loaded from JSON: " + details.size() + " championships");

                    if (details.isEmpty()) {
                        Log.e("DATA_INIT", "No data loaded from JSON!");
                        return;
                    }

                    // Преобразуем в Championship и сохраняем в БД
                    for (ChampionshipDetail detail : details) {
                        Championship championship = new Championship(
                                detail.getYear(),
                                getHostCountryByYear(detail.getYear()),
                                getWinnerByYear(detail.getYear()),
                                getFinalMatchByYear(detail.getYear()),
                                getDescriptionByYear(detail.getYear())
                        );

                        // Устанавливаем группы и плей-офф
                        championship.setGroups(detail.getGroups());
                        championship.setPlayoffStage(detail.getPlayoffStage());

                        // Вставляем чемпионат
                        db.championshipDao().insertAll(Arrays.asList(championship));
                    }

                    // Проверяем результат
                    int newCount = db.championshipDao().getAllChampionships().size();
                    Log.d("DATA_INIT", "After initialization: " + newCount + " championships");

                } else {
                    Log.d("DATA_INIT", "Data already exists, skipping initialization");
                }

            } catch (Exception e) {
                Log.e("DATA_INIT", "Error initializing data: " + e.getMessage());
                e.printStackTrace();
            }
        }).start();
    }

    private static List<ChampionshipDetail> loadDetailsFromJson(Context context) {
        try (InputStream is = context.getAssets().open("worldcup_details.json")) {
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            String json = new String(buffer, "UTF-8");

            Gson gson = new Gson();
            ChampionshipDetail[] detailsArray = gson.fromJson(json, ChampionshipDetail[].class);
            Log.d("DATA_INIT", "Successfully parsed JSON: " + detailsArray.length + " items");
            return Arrays.asList(detailsArray);
        } catch (IOException e) {
            Log.e("DATA_INIT", "Error loading JSON: " + e.getMessage());
            e.printStackTrace();
            return Arrays.asList();
        }
    }

    private static String getHostCountryByYear(int year) {
        switch (year) {
            case 2022: return "Катар";
            case 2018: return "Россия";
            case 2014: return "Бразилия";
            case 2010: return "ЮАР";
            case 2006: return "Германия";
            case 2002: return "Южная Корея/Япония";
            case 1998: return "Франция";
            case 1994: return "США";
            case 1990: return "Италия";
            case 1986: return "Мексика";
            case 1982: return "Испания";
            case 1978: return "Аргентина";
            case 1974: return "ФРГ";
            case 1970: return "Мексика";
            case 1966: return "Англия";
            case 1962: return "Чили";
            case 1958: return "Швеция";
            case 1954: return "Швейцария";
            case 1950: return "Бразилия";
            case 1938: return "Франция";
            case 1934: return "Италия";
            case 1930: return "Уругвай";
            default: return "Неизвестно";
        }
    }

    private static String getWinnerByYear(int year) {
        switch (year) {
            case 2022: return "Аргентина";
            case 2018: return "Франция";
            case 2014: return "Германия";
            case 2010: return "Испания";
            case 2006: return "Италия";
            case 2002: return "Бразилия";
            case 1998: return "Франция";
            case 1994: return "Бразилия";
            case 1990: return "ФРГ";
            case 1986: return "Аргентина";
            case 1982: return "Италия";
            case 1978: return "Аргентина";
            case 1974: return "ФРГ";
            case 1970: return "Бразилия";
            case 1966: return "Англия";
            case 1962: return "Бразилия";
            case 1958: return "Бразилия";
            case 1954: return "ФРГ";
            case 1950: return "Уругвай";
            case 1938: return "Италия";
            case 1934: return "Италия";
            case 1930: return "Уругвай";
            default: return "Неизвестно";
        }
    }

    private static String getFinalMatchByYear(int year) {
        switch (year) {
            case 2018: return "Франция 4–2 Хорватия";
            case 2022: return "Аргентина 3–3 (4–2 пен.) Франция";
            case 2014: return "Германия 1–0 Аргентина";
            case 2010: return "Испания 1–0 Нидерланды";
            case 2006: return "Италия 1–1 (5–3 пен.) Франция";
            case 2002: return "Бразилия 2–0 Германия";
            case 1998: return "Франция 3–0 Бразилия";
            case 1994: return "Бразилия 0–0 (3–2 пен.) Италия";
            case 1990: return "ФРГ 1–0 Аргентина";
            case 1986: return "Аргентина 3–2 ФРГ";
            case 1982: return "Италия 3–1 ФРГ";
            case 1978: return "Аргентина 3–1 Нидерланды";
            case 1974: return "ФРГ 2–1 Нидерланды";
            case 1970: return "Бразилия 4–1 Италия";
            case 1966: return "Англия 4–2 ФРГ";
            case 1962: return "Бразилия 3–1 Чехословакия";
            case 1958: return "Бразилия 5–2 Швеция";
            case 1954: return "ФРГ 3–2 Венгрия";
            case 1950: return "Уругвай 2–1 Бразилия";
            case 1938: return "Италия 4–2 Венгрия";
            case 1934: return "Италия 2–1 Чехословакия";
            case 1930: return "Уругвай 4–2 Аргентина";
            default: return "Неизвестно";
        }
    }

    private static String getDescriptionByYear(int year) {
        switch (year) {
            case 2018: return "Чемпионат мира 2018 года в России стал одним из самых зрелищных турниров в истории.";
            case 1930: return "Первый в истории чемпионат мира по футболу, прошедший в Уругвае.";
            default: return "Чемпионат мира ФИФА " + year + " года.";
        }
    }
}