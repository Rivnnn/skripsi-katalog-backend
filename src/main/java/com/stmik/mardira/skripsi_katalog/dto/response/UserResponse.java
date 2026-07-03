package com.stmik.mardira.skripsi_katalog.dto.response;

import com.stmik.mardira.skripsi_katalog.model.enums.RoleEnum;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class UserResponse {

    private Long id;
    private String username;
    private String namaLengkap;
    private String nidn;
    private RoleEnum role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean isActive;
    // password TIDAK dimasukkan
}
