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
    public void shouldHashPasswordWhenSaving() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn("hashed");

        service.salvar(cliente);

        verify(passwordEncoder).encode("plaintext");
        verify(dao).save(cliente);
    }

    @Test
    public void shouldNotRehashBCryptPassword() {
        // A valid BCrypt hash is exactly 60 characters long
        String bcryptHash = "$2a$10$7P0MvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvM12";
        // Let's make sure it is exactly 60.
        // "$2a$10$" is 7. 60 - 7 = 53.
        // "7P0MvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvM" was 52.
        // Adding "1" makes it 53. Total 60.
        // Wait, "7P0M" + 12*"vMvM" = 4 + 48 = 52.
        // "$2a$10$" (7) + 52 = 59.
        // So adding one char makes it 60.

        String realBcryptHash = "$2a$10$7P0MvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvMvM1";

        Cliente cliente = new Cliente();
        cliente.setSenha(realBcryptHash);

        service.salvar(cliente);

        verify(passwordEncoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
