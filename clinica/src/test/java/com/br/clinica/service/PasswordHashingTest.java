package com.br.clinica.service;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.any;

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
    public void shouldHashPlaintextPasswordOnSave() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext123");

        when(passwordEncoder.encode("plaintext123")).thenReturn("$2a$10$hashedpassword");

        clienteService.salvar(cliente);

        verify(passwordEncoder).encode("plaintext123");
        verify(clienteDAO).save(cliente);
        assert cliente.getSenha().equals("$2a$10$hashedpassword");
    }

    @Test
    public void shouldNotRehashAlreadyHashedPassword() {
        String hashed = "$2a$10$alreadyhashed";
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        verify(passwordEncoder, never()).encode(anyString());
        verify(clienteDAO).save(cliente);
        assert cliente.getSenha().equals(hashed);
    }
}
