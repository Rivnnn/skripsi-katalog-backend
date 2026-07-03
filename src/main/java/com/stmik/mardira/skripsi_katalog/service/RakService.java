package com.stmik.mardira.skripsi_katalog.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.dto.request.RakRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.RakResponse;
import com.stmik.mardira.skripsi_katalog.model.Rak;
import com.stmik.mardira.skripsi_katalog.repository.RakRepository;
import com.stmik.mardira.skripsi_katalog.repository.SkripsiRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RakService {

    private final RakRepository rakRepository;
    private final SkripsiRepository skripsiRepository;

    public List<RakResponse> getAll() {
        return rakRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public RakResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public RakResponse create(RakRequest req) {
        Rak rak = Rak.builder()
                .namaRak(req.getNamaRak())
                .baris(req.getBaris())
                .build();
        return toResponse(rakRepository.save(rak));
    }

    @Transactional
    public RakResponse update(Long id, RakRequest req) {
        Rak rak = findOrThrow(id);
        rak.setNamaRak(req.getNamaRak());
        rak.setBaris(req.getBaris());
        return toResponse(rakRepository.save(rak));
    }

    @Transactional
    public void delete(Long id) {
        Rak rak = findOrThrow(id);

        boolean masihDipakai = skripsiRepository.existsByRakId(id);
        if (masihDipakai) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Rak tidak dapat dihapus karena masih digunakan oleh data skripsi");
        }

        rakRepository.delete(rak);
    }

    private Rak findOrThrow(Long id) {
        return rakRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Rak tidak ditemukan"));
    }

    private RakResponse toResponse(Rak r) {
        return RakResponse.builder()
                .id(r.getId())
                .namaRak(r.getNamaRak())
                .baris(r.getBaris())
                .createdAt(r.getCreatedAt())
                .updatedAt(r.getUpdatedAt())
                .build();
    }
}
