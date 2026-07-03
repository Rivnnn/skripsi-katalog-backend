package com.stmik.mardira.skripsi_katalog.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.dto.request.RakRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.RakResponse;
import com.stmik.mardira.skripsi_katalog.model.Rak;
import com.stmik.mardira.skripsi_katalog.repository.RakRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RakService {

    private final RakRepository rakRepository;

    public List<RakResponse> getAll() {
        return rakRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public RakResponse getById(Long id) {
        return toResponse(rakRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Rak tidak ditemukan")));
    }

    public RakResponse create(RakRequest req) {
        if (rakRepository.findByNamaRakAndBaris(req.getNamaRak(), req.getBaris()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Data tidak valid atau sudah ada");
        }
        Rak rak = Rak.builder()
                .namaRak(req.getNamaRak())
                .baris(req.getBaris())
                .build();
        return toResponse(rakRepository.save(rak));
    }

    public RakResponse update(Long id, RakRequest req) {
        Rak rak = rakRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Rak tidak ditemukan"));
        rak.setNamaRak(req.getNamaRak());
        rak.setBaris(req.getBaris());
        return toResponse(rakRepository.save(rak));
    }

    public void delete(Long id) {
        if (!rakRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rak tidak ditemukan");
        }
        rakRepository.deleteById(id);
    }

    // Helper mapper
    private RakResponse toResponse(Rak rak) {
        return RakResponse.builder()
                .id(rak.getId())
                .namaRak(rak.getNamaRak())
                .baris(rak.getBaris())
                .createdAt(rak.getCreatedAt())
                .updatedAt(rak.getUpdatedAt())
                .build();
    }
}
