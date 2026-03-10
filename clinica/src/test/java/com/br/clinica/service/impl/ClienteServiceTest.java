package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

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
    private ClienteService clienteService;

    @Test
    public void whenSavingCliente_passwordShouldBeHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        String hashed = "$2a$10$12345678901234567890123456789012345678901234567890123"; // 60 chars
        when(passwordEncoder.encode("plaintext")).thenReturn(hashed);

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> clienteCaptor = ArgumentCaptor.forClass(Cliente.class);
        verify(dao).save(clienteCaptor.capture());
        verify(passwordEncoder).encode("plaintext");
        assertEquals(hashed, clienteCaptor.getValue().getSenha());
    }

    @Test
    public void whenSavingClienteWithHashedPassword_shouldNotRehash() {
        String hashed = "$2a$10$12345678901234567890123456789012345678901234567890123"; // 60 chars
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> clienteCaptor = ArgumentCaptor.forClass(Cliente.class);
        verify(dao).save(clienteCaptor.capture());
        verify(passwordEncoder, never()).encode(any());
        assertEquals(hashed, clienteCaptor.getValue().getSenha());
    }
}
