package com.stmik.mardira.skripsi_katalog.repository;

import com.stmik.mardira.skripsi_katalog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByNidn(String nidn);
}
