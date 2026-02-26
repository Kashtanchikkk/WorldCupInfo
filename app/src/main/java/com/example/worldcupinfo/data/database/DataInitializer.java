package com.example.worldcupinfo.data.database;

import android.content.Context;
import android.util.Log;

import com.example.worldcupinfo.data.model.Championship;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DataInitializer {

    public static void initializeData(Context context) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            try {
                AppDatabase db = AppDatabase.getInstance(context);

                List<Championship> existingChampionships = db.championshipDao().getAllChampionshipsSync();
                int count = existingChampionships.size();
                Log.d("DATA_INIT", "Current championships in DB: " + count);

                if (count == 0) {
                    Log.d("DATA_INIT", "No data found, initializing...");

                    db.championshipDao().deleteAll();

                    List<Championship> championships = loadChampionshipsFromJson(context);
                    Log.d("DATA_INIT", "Loaded from JSON: " + championships.size() + " championships");

                    for (Championship championship : championships) {
                        championship.setId(0);
                        db.championshipDao().insert(championship);
                    }

                    List<Championship> newChampionships = db.championshipDao().getAllChampionshipsSync();
                    Log.d("DATA_INIT", "After initialization: " + newChampionships.size() + " championships");
                } else {
                    Log.d("DATA_INIT", "Data already exists, skipping initialization");
                }

            } catch (Exception e) {
                Log.e("DATA_INIT", "Error initializing data: " + e.getMessage());
                e.printStackTrace();
            } finally {
                executor.shutdown();
            }
        });
    }

    private static List<Championship> loadChampionshipsFromJson(Context context) {
        try (InputStream is = context.getAssets().open("worldcup_details.json")) {
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            String json = new String(buffer, "UTF-8");

            Gson gson = new Gson();
            Type listType = new TypeToken<List<Championship>>() {}.getType();
            return gson.fromJson(json, listType);

        } catch (IOException e) {
            Log.e("DATA_INIT", "Error loading JSON: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }
}
