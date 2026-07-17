package com.testing.learning.users.service;

import com.testing.learning.users.entity.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> findAll();
    Cliente save(Cliente cliente);
}
