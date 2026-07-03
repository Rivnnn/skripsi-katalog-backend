package com.stmik.mardira.skripsi_katalog.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.dto.request.KurasiRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.model.enums.StatusKurasiEnum;
import com.stmik.mardira.skripsi_katalog.repository.SkripsiRepository;
import com.stmik.mardira.skripsi_katalog.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class KurasiService {

    private final SkripsiRepository skripsiRepository;
    private final UserRepository userRepository;

    public List<SkripsiResponse> getAntrian() {
        return skripsiRepository.findByStatusKurasi(StatusKurasiEnum.MENUNGGU_REVIEW)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public SkripsiResponse validasi(Long id, KurasiRequest req, String usernameKurator) {
        Skripsi skripsi = skripsiRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Skripsi tidak ditemukan"));

        StatusKurasiEnum status;
        try {
            status = StatusKurasiEnum.valueOf(req.getStatus().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status tidak valid. Gunakan: LAYAK atau TIDAK_LAYAK");
        }

        if (status == StatusKurasiEnum.MENUNGGU_REVIEW) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Status tidak valid");
        }

        userRepository.findByUsername(usernameKurator)
                .ifPresent(skripsi::setDikurasiOleh);

        skripsi.setStatusKurasi(status);
        skripsi.setDikurasiAt(LocalDateTime.now());

        return toResponse(skripsiRepository.save(skripsi));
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
