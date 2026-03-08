package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @Mock
    private IClienteDAO dao;

    @Spy
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        clienteService.salvar(cliente);

        assertNotEquals("rawPassword", cliente.getSenha());
        verify(passwordEncoder).encode("rawPassword");
        verify(dao).save(cliente);
    }

    @Test
    public void testSalvarDoesNotRehashPassword() {
        String hashed = passwordEncoder.encode("rawPassword");
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        assertEquals(hashed, cliente.getSenha());
    }
}
