package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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

    private static final String MOCK_HASH = "$2a$10$12345678901234567890123456789012345678901234567890123";

    @Test
    public void testSalvarHashesPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn(MOCK_HASH);

        service.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(dao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertEquals(MOCK_HASH, savedPassword);
        assertTrue(savedPassword.startsWith("$2"));
        assertEquals(60, savedPassword.length());
    }

    @Test
    public void testSalvarDoesNotRehash() {
        Cliente cliente = new Cliente();
        cliente.setSenha(MOCK_HASH);

        service.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(dao).save(captor.capture());
        verify(passwordEncoder, never()).encode(any());

        assertEquals(MOCK_HASH, captor.getValue().getSenha());
    }
}
