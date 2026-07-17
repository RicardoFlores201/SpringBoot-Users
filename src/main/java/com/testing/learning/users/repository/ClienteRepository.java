package com.testing.learning.users.repository;

import com.testing.learning.users.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByUsername(String username);

    boolean existsByUsername(String username);
}
