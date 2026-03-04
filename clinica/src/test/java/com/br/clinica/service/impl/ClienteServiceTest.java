package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @Mock
    private IClienteDAO dao;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        clienteService.salvar(cliente);

        assertEquals("$2a$10$hashedpassword", cliente.getSenha());
        verify(dao).save(cliente);
    }

    @Test
    public void testSalvarDoesNotRehash() {
        Cliente cliente = new Cliente();
        cliente.setSenha("$2a$10$alreadyhashed");

        clienteService.salvar(cliente);

        assertEquals("$2a$10$alreadyhashed", cliente.getSenha());
        verify(dao).save(cliente);
    }
}
