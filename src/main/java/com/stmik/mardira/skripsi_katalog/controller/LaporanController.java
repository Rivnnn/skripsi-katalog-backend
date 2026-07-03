package com.stmik.mardira.skripsi_katalog.controller;

import java.util.List;

// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
// import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.service.LaporanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/laporan")
@RequiredArgsConstructor
public class LaporanController {

    private final LaporanService laporanService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SkripsiResponse>>> preview(
            @RequestParam int tahun,
            @RequestParam(defaultValue = "1") int bulanDari,
            @RequestParam(defaultValue = "12") int bulanSampai) {
        return ResponseEntity.ok(ApiResponse.ok("OK",
                laporanService.getPreview(tahun, bulanDari, bulanSampai)));
    }
}
