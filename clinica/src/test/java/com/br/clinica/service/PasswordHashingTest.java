package com.br.clinica.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.service.impl.ClienteService;

@ExtendWith(MockitoExtension.class)
public class PasswordHashingTest {

    @Mock
    private IClienteDAO clienteDao;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        when(passwordEncoder.encode("rawPassword")).thenReturn("$2a$10$encodedPassword");

        clienteService.salvar(cliente);

        assertEquals("$2a$10$encodedPassword", cliente.getSenha());
        verify(passwordEncoder).encode("rawPassword");
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testSalvarDoesNotHashAlreadyHashedPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("$2a$10$alreadyEncoded");

        clienteService.salvar(cliente);

        assertEquals("$2a$10$alreadyEncoded", cliente.getSenha());
        verify(passwordEncoder, never()).encode(anyString());
        verify(clienteDao).save(cliente);
    }
}
