package com.stmik.mardira.skripsi_katalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stmik.mardira.skripsi_katalog.dto.request.LoginRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.LoginResponse;
import com.stmik.mardira.skripsi_katalog.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Login berhasil", authService.login(req)));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
        return ResponseEntity.ok(ApiResponse.ok("Logout berhasil. Hapus token di sisi client.", null));
    }
}
