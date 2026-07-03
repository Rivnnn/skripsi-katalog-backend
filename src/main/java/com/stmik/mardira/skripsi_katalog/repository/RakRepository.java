package com.stmik.mardira.skripsi_katalog.repository;

import com.stmik.mardira.skripsi_katalog.model.Rak;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RakRepository extends JpaRepository<Rak, Long> {

    Optional<Rak> findByNamaRakAndBaris(String namaRak, String baris);
}
