package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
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
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private ClienteService service;

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("$2a$10$hashedPassword60charsLongExactlyForTestingPurposeOnly12345");

        service.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(encoder).encode("rawPassword");
        verify(dao).save(cliente);
    }
}
