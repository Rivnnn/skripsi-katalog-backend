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

import com.stmik.mardira.skripsi_katalog.dto.request.SkripsiRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.service.SkripsiService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/skripsi")
@RequiredArgsConstructor
public class SkripsiController {

    private final SkripsiService skripsiService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SkripsiResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("OK", skripsiService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SkripsiResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", skripsiService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SkripsiResponse>> create(@RequestBody SkripsiRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Data Skripsi Berhasil Disimpan", skripsiService.create(req)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SkripsiResponse>> update(@PathVariable Long id, @RequestBody SkripsiRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Data Berhasil Diperbarui", skripsiService.update(id, req)));
    }

    @PutMapping("/{id}/ketersediaan")
    public ResponseEntity<ApiResponse<SkripsiResponse>> toggleKetersediaan(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Status Berhasil Diubah", skripsiService.toggleKetersediaan(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        skripsiService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Data Skripsi Berhasil Dihapus", null));
    }
}
