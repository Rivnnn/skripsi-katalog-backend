package com.stmik.mardira.skripsi_katalog.controller;

import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.service.PublikService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publik")
@RequiredArgsConstructor
public class PublikController {

    private final PublikService publikService;

    @GetMapping("/cari")
    public ResponseEntity<ApiResponse<List<SkripsiResponse>>> cari(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer tahunDari,
            @RequestParam(required = false) Integer tahunSampai) {

        List<SkripsiResponse> hasil = publikService.cari(keyword, tahunDari, tahunSampai);

        if (hasil.isEmpty()) {
            return ResponseEntity.ok(ApiResponse.error(
                    "Maaf, referensi terkurasi untuk pencarian tersebut belum tersedia"));
        }

        return ResponseEntity.ok(ApiResponse.ok("OK", hasil));
    }

    @GetMapping("/skripsi/{id}")
    public ResponseEntity<ApiResponse<SkripsiResponse>> detail(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", publikService.detail(id)));
    }
}
