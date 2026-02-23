package com.example.worldcupinfo.repository;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.User;

public class UserRepository {
    private AppDatabase db;
    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "UserSession";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_USER_ROLE = "userRole";

    public UserRepository(Context context) {
        db = AppDatabase.getInstance(context);
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean registerUser(User user) {
        User existing = db.userDao().getUserByEmail(user.email);
        if (existing != null) {
            return false;
        }

        db.userDao().insertUser(user);
        return true;
    }

    public User login(String email, String password) {
        User user = db.userDao().login(email, password);
        if (user != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(KEY_IS_LOGGED_IN, true);
            editor.putString(KEY_USER_EMAIL, email);
            editor.putString(KEY_USER_ROLE, user.role);
            editor.apply();
        }
        return user;
    }

    public boolean isUserLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }

    public String getCurrentUserEmail() {
        return sharedPreferences.getString(KEY_USER_EMAIL, "");
    }

    public String getCurrentUserRole() {
        return sharedPreferences.getString(KEY_USER_ROLE, "user");
    }

    public boolean isAdmin() {
        return "admin".equals(getCurrentUserRole());
    }
}