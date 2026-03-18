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
    private ClienteService service;

    @Test
    public void shouldHashPlaintextPasswordOnSave() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext123");

        when(passwordEncoder.encode("plaintext123")).thenReturn("$2a$10$hashedpassword");

        service.salvar(cliente);

        assert cliente.getSenha().equals("$2a$10$hashedpassword");
        verify(passwordEncoder).encode("plaintext123");
        verify(dao).save(cliente);
    }

    @Test
    public void shouldNotRehashAlreadyHashedPasswordOnSave() {
        String alreadyHashed = "$2a$10$existinghash";
        Cliente cliente = new Cliente();
        cliente.setSenha(alreadyHashed);

        service.salvar(cliente);

        assert cliente.getSenha().equals(alreadyHashed);
        verify(passwordEncoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
