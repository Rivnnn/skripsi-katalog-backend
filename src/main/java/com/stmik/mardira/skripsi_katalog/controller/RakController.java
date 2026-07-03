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

import com.stmik.mardira.skripsi_katalog.dto.request.RakRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.RakResponse;
import com.stmik.mardira.skripsi_katalog.service.RakService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/rak")
@RequiredArgsConstructor
public class RakController {

    private final RakService rakService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RakResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("OK", rakService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RakResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", rakService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RakResponse>> create(@RequestBody RakRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Data Rak Berhasil Disimpan", rakService.create(req)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RakResponse>> update(@PathVariable Long id, @RequestBody RakRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Data Rak Berhasil Diperbarui", rakService.update(id, req)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        rakService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Data Rak Berhasil Dihapus", null));
    }
}
