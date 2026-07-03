package com.stmik.mardira.skripsi_katalog.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stmik.mardira.skripsi_katalog.dto.request.KurasiRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.ApiResponse;
import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.service.KurasiService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/kurasi")
@RequiredArgsConstructor
public class KurasiController {

    private final KurasiService kurasiService;

    @GetMapping("/antrian")
    public ResponseEntity<ApiResponse<List<SkripsiResponse>>> getAntrian() {
        return ResponseEntity.ok(ApiResponse.ok("OK", kurasiService.getAntrian()));
    }

    @PutMapping("/{id}/validasi")
    public ResponseEntity<ApiResponse<SkripsiResponse>> validasi(
            @PathVariable Long id,
            @RequestBody KurasiRequest req,
            Authentication auth) {

        String pesan = req.getStatus().equalsIgnoreCase("LAYAK")
                ? "Skripsi berhasil ditandai Layak"
                : "Skripsi berhasil ditandai Tidak Layak";

        return ResponseEntity.ok(ApiResponse.ok(pesan,
                kurasiService.validasi(id, req, auth.getName())));
    }
}
