package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.impl.ClienteService;
import com.br.clinica.service.impl.MedicoService;

@ExtendWith(MockitoExtension.class)
public class PasswordHashingTest {

    @Mock
    private IClienteDAO clienteDAO;

    @Mock
    private IMedicoDAO medicoDAO;

    @Spy
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @InjectMocks
    private ClienteService clienteService;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword123");

        clienteService.salvar(cliente);

        assertNotEquals("rawPassword123", cliente.getSenha());
        assertTrue(passwordEncoder.matches("rawPassword123", cliente.getSenha()));
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword456");

        medicoService.salvar(medico);

        assertNotEquals("rawPassword456", medico.getSenha());
        assertTrue(passwordEncoder.matches("rawPassword456", medico.getSenha()));
    }

    @Test
    public void testClientePasswordIsNotRehashed() {
        String existingHash = passwordEncoder.encode("oldPassword");
        Cliente cliente = new Cliente();
        cliente.setSenha(existingHash);

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2a$") || cliente.getSenha().startsWith("$2b$") || cliente.getSenha().startsWith("$2y$"));
        assertTrue(passwordEncoder.matches("oldPassword", cliente.getSenha()));
    }

    @Test
    public void testMedicoPasswordIsNotRehashed() {
        String existingHash = passwordEncoder.encode("oldPassword");
        Medico medico = new Medico();
        medico.setSenha(existingHash);

        medicoService.salvar(medico);

        assertTrue(medico.getSenha().startsWith("$2a$") || medico.getSenha().startsWith("$2b$") || medico.getSenha().startsWith("$2y$"));
        assertTrue(passwordEncoder.matches("oldPassword", medico.getSenha()));
    }
}
