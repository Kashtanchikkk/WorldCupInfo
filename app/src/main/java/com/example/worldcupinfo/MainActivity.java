package com.example.worldcupinfo;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.worldcupinfo.data.database.DataInitializer;
import com.example.worldcupinfo.repository.UserRepository;

public class MainActivity extends AppCompatActivity {

    private NavController navController;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим Toolbar по ID
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        userRepository = new UserRepository(this);

        // Инициализация данных ДО настройки навигации
        DataInitializer.initializeData(this);
        Log.d("MAIN_ACTIVITY", "Data initialization started");

        // Правильное получение NavController через NavHostFragment
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();

            // Проверяем, авторизован ли пользователь
            if (userRepository.isUserLoggedIn()) {
                // Если авторизован, переходим на главный экран
                navController.navigate(R.id.homeFragment);
            } else {
                // Если не авторизован, остаемся на регистрации/входе
                navController.navigate(R.id.registerFragment);
            }

            // Слушатель изменений destinations
            navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
                // Скрываем Action Bar для регистрации и входа
                if (destination.getId() == R.id.registerFragment ||
                        destination.getId() == R.id.loginFragment) {
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().hide();
                    }
                } else {
                    // Показываем Action Bar для других фрагментов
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