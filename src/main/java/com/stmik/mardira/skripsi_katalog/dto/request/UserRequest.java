package com.stmik.mardira.skripsi_katalog.dto.request;

import lombok.Data;

@Data
public class UserRequest {

    private String username;
    private String password;
    private String namaLengkap;
    private String nidn;
}
