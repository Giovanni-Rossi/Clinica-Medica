package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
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
import com.br.clinica.service.impl.ClienteService;

@ExtendWith(MockitoExtension.class)
public class PasswordHashingTest {

    @Mock
    private IClienteDAO clienteDAO;

    @Mock
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void testPasswordIsHashedOnSave() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("$2a$10$hashedPassword");

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(encoder).encode("rawPassword");
        verify(clienteDAO).save(cliente);
    }
}
