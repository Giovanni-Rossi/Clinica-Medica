package com.br.clinica.security;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.service.impl.ClienteService;

@ExtendWith(MockitoExtension.class)
public class PasswordHashingTest {

    @Mock
    private IClienteDAO clienteDao;

    @Spy
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void testSalvarHashesPlaintextPassword() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext123");

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertNotEquals("plaintext123", savedPassword);
        assertTrue(passwordEncoder.matches("plaintext123", savedPassword));
        assertTrue(savedPassword.startsWith("$2a$"));
    }

    @Test
    public void testSalvarDoesNotRehashBCryptPassword() {
        String existingHash = passwordEncoder.encode("existing123");
        Cliente cliente = new Cliente();
        cliente.setSenha(existingHash);

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDao).save(captor.capture());

        assertEquals(existingHash, captor.getValue().getSenha());
    }

    private void assertEquals(Object expected, Object actual) {
        if (expected == null && actual == null) return;
        if (expected != null && expected.equals(actual)) return;
        throw new AssertionError("Expected: " + expected + ", but was: " + actual);
    }
}
