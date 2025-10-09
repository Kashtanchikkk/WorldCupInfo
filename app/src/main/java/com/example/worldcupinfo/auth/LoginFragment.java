package com.example.worldcupinfo.auth;

import android.os.Bundle;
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
import com.example.worldcupinfo.databinding.FragmentLoginBinding;
import com.example.worldcupinfo.repository.UserRepository;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private UserRepository userRepository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentLoginBinding.inflate(inflater, container, false);
        userRepository = new UserRepository(requireContext());

        binding.btnLogin.setOnClickListener(v -> loginUser());
        binding.tvGoToRegister.setOnClickListener(v ->
                Navigation.findNavController(v)
                        .navigate(R.id.action_loginFragment_to_registerFragment)
        );

        return binding.getRoot();
    }

    private void loginUser() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(getContext(), "Введите email и пароль", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = userRepository.login(email, password);

        if (user != null) {
            Toast.makeText(getContext(), "Вход выполнен!", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(binding.getRoot())
                    .navigate(R.id.action_loginFragment_to_homeFragment);
        } else {
            Toast.makeText(getContext(), "Неверные данные", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}