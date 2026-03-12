package com.br.clinica.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    public void deveHashearSenhaAoSalvar() {
        Cliente cliente = new Cliente();
        cliente.setSenha("senha123");

        when(encoder.encode("senha123")).thenReturn("$2a$10$hashedpassword");

        service.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2"));
        verify(encoder).encode("senha123");
        verify(dao).save(cliente);
    }

    @Test
    public void naoDeveHashearSenhaJaHasheada() {
        Cliente cliente = new Cliente();
        String hashed = "$2a$10$alreadyhashed";
        cliente.setSenha(hashed);

        service.salvar(cliente);

        assertTrue(cliente.getSenha().equals(hashed));
        verify(dao).save(cliente);
    }
}
