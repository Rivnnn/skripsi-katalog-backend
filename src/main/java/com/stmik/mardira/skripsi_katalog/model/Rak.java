package com.stmik.mardira.skripsi_katalog.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

import java.util.List;

@Entity
@Table(
        name = "rak",
        uniqueConstraints = @UniqueConstraint(columnNames = {"nama_rak", "baris"})
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rak {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama_rak", nullable = false)
    private String namaRak; // contoh: "Rak A", "Rak B"

    @Column(nullable = false)
    private String baris; // contoh: "Baris 1", "Baris 2"

    @OneToMany(mappedBy = "rak", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Skripsi> skripsiList;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
