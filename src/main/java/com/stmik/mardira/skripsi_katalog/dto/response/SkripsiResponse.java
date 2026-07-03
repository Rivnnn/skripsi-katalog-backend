package com.stmik.mardira.skripsi_katalog.dto.response;

import java.time.LocalDateTime;

import com.stmik.mardira.skripsi_katalog.model.enums.StatusFisikEnum;
import com.stmik.mardira.skripsi_katalog.model.enums.StatusKurasiEnum;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SkripsiResponse {

    private Long id;
    private String judul;
    private String penulis;
    private Integer tahun;
    private String abstrak;
    private StatusKurasiEnum statusKurasi;
    private StatusFisikEnum statusFisik;
    private Long rakId;
    private String namaRak;
    private String baris;
    private String dikurasiOleh;
    private LocalDateTime dikurasiAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
