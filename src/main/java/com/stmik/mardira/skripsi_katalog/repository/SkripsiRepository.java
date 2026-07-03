package com.stmik.mardira.skripsi_katalog.repository;

import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.model.enums.StatusKurasiEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SkripsiRepository extends JpaRepository<Skripsi, Long> {

    // UC-07: antrean kurasi dosen
    List<Skripsi> findByStatusKurasi(StatusKurasiEnum status);

    // UC-08: pencarian publik — hanya LAYAK, support keyword + filter tahun
    @Query("""
        SELECT s FROM Skripsi s
        WHERE s.statusKurasi = 'LAYAK'
        AND (:keyword IS NULL OR LOWER(s.judul) LIKE LOWER(CONCAT('%', :keyword, '%'))
             OR LOWER(s.penulis) LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND (:tahunDari IS NULL OR s.tahun >= :tahunDari)
        AND (:tahunSampai IS NULL OR s.tahun <= :tahunSampai)
    """)
    List<Skripsi> searchPublik(
            @Param("keyword") String keyword,
            @Param("tahunDari") Integer tahunDari,
            @Param("tahunSampai") Integer tahunSampai
    );

    // UC-06: laporan berdasarkan rentang bulan-tahun
    @Query("""
        SELECT s FROM Skripsi s
        WHERE YEAR(s.createdAt) = :tahun
        AND MONTH(s.createdAt) BETWEEN :bulanDari AND :bulanSampai
    """)
    List<Skripsi> findForLaporan(
            @Param("tahun") int tahun,
            @Param("bulanDari") int bulanDari,
            @Param("bulanSampai") int bulanSampai
    );

    // Dipakai RakService.delete() — cegah hapus rak yang masih dipakai skripsi
    boolean existsByRakId(Long rakId);

    // Dipakai UserService.delete() — cegah hapus user yang masih tercatat sebagai pengkurasi
    boolean existsByDikurasiOleh(Long userId);
}
