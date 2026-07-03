package com.stmik.mardira.skripsi_katalog.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stmik.mardira.skripsi_katalog.dto.request.UserRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.UserResponse;
import com.stmik.mardira.skripsi_katalog.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("OK", userService.getAll()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> create(@RequestBody UserRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Akun Berhasil Dibuat", userService.create(req)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @PathVariable Long id, @RequestBody UserRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Data Akun Berhasil Diperbarui", userService.update(id, req)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Akun Berhasil Dihapus", null));
    }
}
