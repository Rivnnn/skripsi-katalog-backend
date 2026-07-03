package com.stmik.mardira.skripsi_katalog.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RakResponse {

    private Long id;
    private String namaRak;
    private String baris;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
