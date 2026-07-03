package com.stmik.mardira.skripsi_katalog.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.dto.request.SkripsiRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.model.Rak;
import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.model.enums.StatusFisikEnum;
import com.stmik.mardira.skripsi_katalog.repository.RakRepository;
import com.stmik.mardira.skripsi_katalog.repository.SkripsiRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SkripsiService {

    private final SkripsiRepository skripsiRepository;
    private final RakRepository rakRepository;

    public List<SkripsiResponse> getAll() {
        return skripsiRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public SkripsiResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public SkripsiResponse create(SkripsiRequest req) {
        Rak rak = rakRepository.findById(req.getRakId())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Rak tidak ditemukan"));
        Skripsi skripsi = Skripsi.builder()
                .judul(req.getJudul())
                .penulis(req.getPenulis())
                .tahun(req.getTahun())
                .abstrak(req.getAbstrak())
                .rak(rak)
                .build();
        return toResponse(skripsiRepository.save(skripsi));
    }

    @Transactional
    public SkripsiResponse update(Long id, SkripsiRequest req) {
        Skripsi skripsi = findOrThrow(id);
        Rak rak = rakRepository.findById(req.getRakId())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Rak tidak ditemukan"));
        skripsi.setJudul(req.getJudul());
        skripsi.setPenulis(req.getPenulis());
        skripsi.setTahun(req.getTahun());
        skripsi.setAbstrak(req.getAbstrak());
        skripsi.setRak(rak);
        return toResponse(skripsiRepository.save(skripsi));
    }

    @Transactional
    public void delete(Long id) {
        if (!skripsiRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Skripsi tidak ditemukan");
        }
        skripsiRepository.deleteById(id);
    }

    @Transactional
    public SkripsiResponse toggleKetersediaan(Long id) {
        Skripsi skripsi = findOrThrow(id);
        skripsi.setStatusFisik(
                skripsi.getStatusFisik() == StatusFisikEnum.TERSEDIA
                ? StatusFisikEnum.SEDANG_DIBACA
                : StatusFisikEnum.TERSEDIA
        );
        return toResponse(skripsiRepository.save(skripsi));
    }

    private Skripsi findOrThrow(Long id) {
        return skripsiRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Skripsi tidak ditemukan"));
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
