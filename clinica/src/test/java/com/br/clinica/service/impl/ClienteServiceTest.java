package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

import org.junit.jupiter.api.BeforeEach;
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

    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente();
        cliente.setEmail("test@test.com");
        cliente.setSenha("plaintext");
    }

    @Test
    void testSalvarHashesPlaintextPassword() {
        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        clienteService.salvar(cliente);

        assertEquals("$2a$10$hashedpassword", cliente.getSenha());
        verify(passwordEncoder).encode("plaintext");
        verify(dao).save(cliente);
    }

    @Test
    void testSalvarDoesNotHashAlreadyHashedPassword() {
        String hashed = "$2a$10$alreadyhashedpassword60charslongpadding123456789012345";
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        assertEquals(hashed, cliente.getSenha());
        verify(passwordEncoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
