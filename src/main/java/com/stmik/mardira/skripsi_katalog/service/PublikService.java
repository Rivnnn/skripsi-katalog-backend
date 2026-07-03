package com.stmik.mardira.skripsi_katalog.service;

import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.model.enums.StatusKurasiEnum;
import com.stmik.mardira.skripsi_katalog.repository.SkripsiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PublikService {

    private final SkripsiRepository skripsiRepository;

    public List<SkripsiResponse> cari(String keyword, Integer tahunDari, Integer tahunSampai) {
        return skripsiRepository.searchPublik(keyword, tahunDari, tahunSampai)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SkripsiResponse detail(Long id) {
        return skripsiRepository.findById(id)
                .filter(s -> s.getStatusKurasi() == StatusKurasiEnum.LAYAK)
                .map(this::toResponse)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Skripsi tidak ditemukan atau belum terkurasi"));
    }

    private SkripsiResponse toResponse(Skripsi s) {
        return SkripsiResponse.builder()
                .id(s.getId())
                .judul(s.getJudul())
                .penulis(s.getPenulis())
                .tahun(s.getTahun())
                .abstrak(s.getAbstrak())
                .statusKurasi(s.getStatusKurasi())
                .statusFisik(s.getStatusFisik())
                .rakId(s.getRak().getId())
                .namaRak(s.getRak().getNamaRak())
                .baris(s.getRak().getBaris())
                .dikurasiOleh(s.getDikurasiOleh() != null ? s.getDikurasiOleh().getNamaLengkap() : null)
                .dikurasiAt(s.getDikurasiAt())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }
}
