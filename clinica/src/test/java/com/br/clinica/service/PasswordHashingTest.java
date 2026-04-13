package com.br.clinica.service;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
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
    private IClienteDAO clienteDao;

    @Mock
    private IMedicoDAO medicoDao;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        when(passwordEncoder.encode("rawPassword")).thenReturn("$2a$10$hashedPassword");

        clienteService.salvar(cliente);

        verify(passwordEncoder).encode("rawPassword");
        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword");

        when(passwordEncoder.encode("rawPassword")).thenReturn("$2a$10$hashedPassword");

        medicoService.salvar(medico);

        verify(passwordEncoder).encode("rawPassword");
        assertTrue(medico.getSenha().startsWith("$2a$"));
        verify(medicoDao).save(medico);
    }

    @Test
    public void testPasswordIsNotRehashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("$2a$10$alreadyHashed");

        clienteService.salvar(cliente);

        // Should not call encode if already hashed
        verify(passwordEncoder, org.mockito.Mockito.never()).encode(anyString());
        verify(clienteDao).save(cliente);
    }
}
