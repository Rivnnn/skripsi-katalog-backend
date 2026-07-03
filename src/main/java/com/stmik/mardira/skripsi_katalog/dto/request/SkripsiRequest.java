package com.stmik.mardira.skripsi_katalog.dto.request;

import lombok.Data;

@Data
public class SkripsiRequest {

    private String judul;
    private String penulis;
    private Integer tahun;
    private String abstrak;
    private Long rakId;
}
