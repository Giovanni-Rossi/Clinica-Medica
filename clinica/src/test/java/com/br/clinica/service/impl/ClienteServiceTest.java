package com.br.clinica.service.impl;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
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
    public void shouldHashRawPasswordOnSave() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("hashedPassword");

        service.salvar(cliente);

        verify(encoder).encode("rawPassword");
        verify(dao).save(cliente);
        assert(cliente.getSenha().equals("hashedPassword"));
    }

    @Test
    public void shouldNotDoubleHashOnSave() {
        String existingHash = "$2a$10$abcdefghijklmnopqrstuvwxyz01234567890123456789";
        Cliente cliente = new Cliente();
        cliente.setSenha(existingHash);

        service.salvar(cliente);

        verify(encoder, never()).encode(anyString());
        verify(dao).save(cliente);
        assert(cliente.getSenha().equals(existingHash));
    }
}
