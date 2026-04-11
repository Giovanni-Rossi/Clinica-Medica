package com.br.clinica.service;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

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
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private ClienteService clienteService;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    public void testClientePasswordHashing() {
        Cliente cliente = new Cliente();
        cliente.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("$2a$10$hashedPassword");

        clienteService.salvar(cliente);

        assertEquals("$2a$10$hashedPassword", cliente.getSenha());
        verify(encoder, times(1)).encode("rawPassword");
        verify(clienteDao, times(1)).save(cliente);
    }

    @Test
    public void testClientePasswordNotRehashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("$2b$10$alreadyHashed");

        clienteService.salvar(cliente);

        assertEquals("$2b$10$alreadyHashed", cliente.getSenha());
        verify(encoder, never()).encode(anyString());
        verify(clienteDao, times(1)).save(cliente);
    }

    @Test
    public void testMedicoPasswordHashing() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("$2y$10$hashedPassword");

        medicoService.salvar(medico);

        assertEquals("$2y$10$hashedPassword", medico.getSenha());
        verify(encoder, times(1)).encode("rawPassword");
        verify(medicoDao, times(1)).save(medico);
    }
}
