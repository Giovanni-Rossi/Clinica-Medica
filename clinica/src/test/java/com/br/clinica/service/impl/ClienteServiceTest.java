package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;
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
        cliente.setSenha("plaintext");

        when(encoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        service.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(encoder).encode("plaintext");
        verify(dao).save(cliente);
    }

    @Test
    public void testSalvarDoesNotRehash() {
        Cliente cliente = new Cliente();
        String alreadyHashed = "$2a$10$alreadyhashed";
        cliente.setSenha(alreadyHashed);

        service.salvar(cliente);

        assertTrue(cliente.getSenha().equals(alreadyHashed));
        verify(dao).save(cliente);
    }
}
