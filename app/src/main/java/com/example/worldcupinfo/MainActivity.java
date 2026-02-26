package com.example.worldcupinfo;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.database.DataInitializer;
import com.example.worldcupinfo.repository.UserRepository;

public class MainActivity extends AppCompatActivity {

    private NavController navController;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        userRepository = new UserRepository(this);

        DataInitializer.initializeData(this);
        Log.d("MAIN_ACTIVITY", "Data initialization started");

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();

            if (userRepository.isUserLoggedIn()) {
                navController.navigate(R.id.homeFragment);
            } else {
                navController.navigate(R.id.registerFragment);
            }

            navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
                if (destination.getId() == R.id.registerFragment ||
                        destination.getId() == R.id.loginFragment) {
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().hide();
                    }
                } else {
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().show();
                    }
                }
            });
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
}