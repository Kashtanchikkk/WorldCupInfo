package com.example.worldcupinfo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.dao.ChampionshipDao;
import com.example.worldcupinfo.data.model.Championship;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

}