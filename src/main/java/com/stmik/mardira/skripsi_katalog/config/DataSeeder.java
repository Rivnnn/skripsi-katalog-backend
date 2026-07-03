package com.stmik.mardira.skripsi_katalog.config;

import com.stmik.mardira.skripsi_katalog.model.User;
import com.stmik.mardira.skripsi_katalog.model.enums.RoleEnum;
import com.stmik.mardira.skripsi_katalog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .namaLengkap("Administrator Perpustakaan")
                    .role(RoleEnum.admin)
                    .build();
            userRepository.save(admin);
            log.info("✅ Admin default berhasil dibuat: username=admin, password=admin123");
        }
    }
}
