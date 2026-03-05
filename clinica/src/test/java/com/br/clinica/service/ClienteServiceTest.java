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
public class ClienteServiceTest {

    @Mock
    private IClienteDAO dao;

    @Mock
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private ClienteService service;

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plainPassword");

        when(encoder.encode("plainPassword")).thenReturn("$2a$10$hashedPassword");

        service.salvar(cliente);

        verify(encoder).encode("plainPassword");
        verify(dao).save(cliente);
    }

    @Test
    public void testSalvarDoesNotRehashHashedPassword() {
        Cliente cliente = new Cliente();
        String hashedSenha = "$2a$10$alreadyHashed";
        cliente.setSenha(hashedSenha);

        service.salvar(cliente);

        verify(encoder, never()).encode(anyString());
        verify(dao).save(cliente);
    }
}
