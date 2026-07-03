package com.stmik.mardira.skripsi_katalog.model;

import com.stmik.mardira.skripsi_katalog.model.enums.StatusFisikEnum;
import com.stmik.mardira.skripsi_katalog.model.enums.StatusKurasiEnum;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "skripsi")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skripsi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String judul;

    @Column(nullable = false)
    private String penulis;

    @Column(nullable = false)
    private Integer tahun;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String abstrak;

    // Default saat entri baru → MENUNGGU_REVIEW
    @Enumerated(EnumType.STRING)
    @Column(name = "status_kurasi", nullable = false)
    @Builder.Default
    private StatusKurasiEnum statusKurasi = StatusKurasiEnum.MENUNGGU_REVIEW;

    // Default saat entri baru → TERSEDIA
    @Enumerated(EnumType.STRING)
    @Column(name = "status_fisik", nullable = false)
    @Builder.Default
    private StatusFisikEnum statusFisik = StatusFisikEnum.TERSEDIA;

    // Relasi ke Rak (Many skripsi → One rak)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rak_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Rak rak;

    // Dosen yang mengkurasi (bisa null sebelum dikurasi)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dikurasi_oleh")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private User dikurasiOleh;

    @Column(name = "dikurasi_at")
    private LocalDateTime dikurasiAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
