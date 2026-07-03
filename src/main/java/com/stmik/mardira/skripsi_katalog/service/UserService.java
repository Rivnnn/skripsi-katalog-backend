package com.stmik.mardira.skripsi_katalog.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.dto.request.UserRequest;
import com.stmik.mardira.skripsi_katalog.dto.response.UserResponse;
import com.stmik.mardira.skripsi_katalog.model.User;
import com.stmik.mardira.skripsi_katalog.model.enums.RoleEnum;
import com.stmik.mardira.skripsi_katalog.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public UserResponse create(UserRequest req) {
        if (userRepository.existsByNidn(req.getNidn())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "NIDN sudah digunakan");
        }
        User user = User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .namaLengkap(req.getNamaLengkap())
                .nidn(req.getNidn())
                .role(RoleEnum.dosen)
                .build();
        return toResponse(userRepository.save(user));
    }

    @Transactional
    public UserResponse update(Long id, UserRequest req) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User tidak ditemukan"));
        if (req.getNamaLengkap() != null) {
            user.setNamaLengkap(req.getNamaLengkap());
        }
        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(req.getPassword()));
        }
        return toResponse(userRepository.save(user));
    }

    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User tidak ditemukan");
        }
        userRepository.deleteById(id);
    }

    private UserResponse toResponse(User u) {
        return UserResponse.builder()
                .id(u.getId())
                .username(u.getUsername())
                .namaLengkap(u.getNamaLengkap())
                .nidn(u.getNidn())
                .role(u.getRole())
                .isActive(u.getIsActive())
                .createdAt(u.getCreatedAt())
                .updatedAt(u.getUpdatedAt())
                .build();
    }

    @Transactional
    public UserResponse toggleActive(Long id) {
        User user = findOrThrow(id);
        user.setIsActive(!user.getIsActive());
        return toResponse(userRepository.save(user));
    }

    private User findOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User tidak ditemukan"));
    }
}
