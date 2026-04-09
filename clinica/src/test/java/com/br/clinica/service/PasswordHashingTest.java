package com.br.clinica.service;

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
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(passwordEncoder).encode("plaintext");
        verify(clienteDAO).save(cliente);
    }

    @Test
    public void testSalvarDoesNotRehash() {
        Cliente cliente = new Cliente();
        cliente.setSenha("$2a$10$alreadyhashed");

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().equals("$2a$10$alreadyhashed"));
        // verify(passwordEncoder, never()).encode(anyString()); // Optional: more strict check
    }
}
