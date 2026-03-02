package com.br.clinica.service.impl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
    private ClienteService service;

    @Test
    public void shouldHashPasswordWhenSaving() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        String hashedPassword = "$2a$10$hashedPassword60charsLongExpectedByRegexPattern123456";
        when(passwordEncoder.encode("rawPassword")).thenReturn(hashedPassword);

        service.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(dao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertEquals(hashedPassword, savedPassword);
        assertTrue(savedPassword.startsWith("$2"));
        assertEquals(60, savedPassword.length());
    }

    @Test
    public void shouldNotHashIfAlreadyHashed() {
        Cliente cliente = new Cliente();
        String alreadyHashed = "$2a$10$hashedPassword60charsLongExpectedByRegexPattern123456";
        cliente.setSenha(alreadyHashed);

        service.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(dao).save(captor.capture());
        assertEquals(alreadyHashed, captor.getValue().getSenha());
    }
}
