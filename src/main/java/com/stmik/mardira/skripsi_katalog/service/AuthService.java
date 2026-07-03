package com.stmik.mardira.skripsi_katalog.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.config.JwtUtil;
import com.stmik.mardira.skripsi_katalog.dto.request.LoginRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.LoginResponse;
import com.stmik.mardira.skripsi_katalog.model.User;
import com.stmik.mardira.skripsi_katalog.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Username atau Password tidak sesuai"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Username atau Password tidak sesuai");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

        return LoginResponse.builder()
                .token(token)
                .role(user.getRole().name())
                .namaLengkap(user.getNamaLengkap())
                .build();
    }
}
