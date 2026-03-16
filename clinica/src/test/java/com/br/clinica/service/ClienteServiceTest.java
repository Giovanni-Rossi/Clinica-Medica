package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.anyString;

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
public class ClienteServiceTest {

    @Mock
    private IClienteDAO dao;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void shouldHashPasswordOnSave() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        // Fixed: Ensure the mocked return value is exactly 60 characters long
        String hashedVal = "$2a$10$12345678901234567890123456789012345678901234567890123";
        assertEquals(60, hashedVal.length());
        when(passwordEncoder.encode("plaintext")).thenReturn(hashedVal);

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2"));
        assertEquals(60, cliente.getSenha().length());
        verify(passwordEncoder).encode("plaintext");
        verify(dao).save(cliente);
    }

    @Test
    public void shouldNotRehashAlreadyHashedPassword() {
        // Fixed: Ensure the hashed password is exactly 60 characters long
        String hashed = "$2a$10$12345678901234567890123456789012345678901234567890123";
        assertEquals(60, hashed.length());
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        assertEquals(hashed, cliente.getSenha());
        verify(passwordEncoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
