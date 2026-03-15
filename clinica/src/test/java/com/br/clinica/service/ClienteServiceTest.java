package com.br.clinica.service;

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

        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpasswordhashedpasswordhashedpasswordhashedpasswor");

        clienteService.salvar(cliente);

        verify(passwordEncoder).encode("plaintext");
        verify(dao).save(cliente);
    }

    @Test
    public void shouldNotRehashBCryptPassword() {
        // A valid BCrypt hash starts with $2 and is exactly 60 characters long.
        // The previous one was 61 characters: $2a$10$hashedpasswordhashedpasswordhashedpasswordhashedpasswor
        // Let's use a 60 character one.
        String existingHash = "$2a$10$12345678901234567890123456789012345678901234567890123";
        Cliente cliente = new Cliente();
        cliente.setSenha(existingHash);

        clienteService.salvar(cliente);

        verify(passwordEncoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
