package com.example.worldcupinfo.repository;

import android.content.Context;

import com.example.worldcupinfo.data.database.AppDatabase;
import com.example.worldcupinfo.data.model.User;

public class UserRepository {
    private AppDatabase db;

    public UserRepository(Context context) {
        db = AppDatabase.getInstance(context);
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
        return db.userDao().login(email, password);
    }
}
