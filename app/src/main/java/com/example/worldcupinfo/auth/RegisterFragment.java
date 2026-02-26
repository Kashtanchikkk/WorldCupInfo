package com.example.worldcupinfo.auth;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.worldcupinfo.R;
import com.example.worldcupinfo.data.model.User;
import com.example.worldcupinfo.databinding.FragmentRegisterBinding;
import com.example.worldcupinfo.repository.UserRepository;

public class RegisterFragment extends Fragment {

    private FragmentRegisterBinding binding;
    private UserRepository userRepository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        userRepository = new UserRepository(requireContext());

        // Кнопка регистрации
        binding.btnRegister.setOnClickListener(v -> registerUser());

        // Переход к экрану входа
        binding.tvGoToLogin.setOnClickListener(v ->
                Navigation.findNavController(v)
                        .navigate(R.id.action_registerFragment_to_loginFragment)
        );

        return binding.getRoot();
    }

    private void registerUser() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirm = binding.etConfirmPassword.getText().toString().trim();

        // Проверка на пустые поля
        if (email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            Toast.makeText(getContext(), "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        // Проверка корректного email
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(getContext(), "Введите корректный email", Toast.LENGTH_SHORT).show();
            return;
        }

        // Проверка совпадения паролей
        if (!password.equals(confirm)) {
            Toast.makeText(getContext(), "Пароли не совпадают", Toast.LENGTH_SHORT).show();
            return;
        }

        // Определение роли
        String role;
        if (email.equalsIgnoreCase("romankashta4ik@gmail.com")) {
            role = "admin";
        } else {
            role = "user";
        }

        // Создание пользователя
        User newUser = new User();
        newUser.email = email;
        newUser.password = password;
        newUser.role = role;

        // Регистрация через репозиторий
        boolean success = userRepository.registerUser(newUser);

        if (success) {
            Toast.makeText(getContext(),
                    "Регистрация успешна! Роль: " + role,
                    Toast.LENGTH_SHORT).show();

            Navigation.findNavController(binding.getRoot())
                    .navigate(R.id.action_registerFragment_to_loginFragment);
        } else {
            Toast.makeText(getContext(), "Пользователь уже существует", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
