package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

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
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private ClienteService service;

    @Test
    public void shouldHashPasswordWhenSaving() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        when(encoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        service.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2"));
        verify(encoder).encode("plaintext");
        verify(dao).save(cliente);
    }

    @Test
    public void shouldNotRehashAlreadyHashedPassword() {
        String hashed = "$2a$10$alreadyhashed";
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        service.salvar(cliente);

        verify(encoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
