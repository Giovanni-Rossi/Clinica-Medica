package com.br.clinica.service;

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
import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.impl.ClienteService;
import com.br.clinica.service.impl.MedicoService;

@ExtendWith(MockitoExtension.class)
public class PasswordServiceTest {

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

        assert cliente.getSenha().equals("$2a$10$hashedPassword");
        verify(encoder).encode("rawPassword");
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testClientePasswordAlreadyHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("$2a$10$alreadyHashed");

        clienteService.salvar(cliente);

        assert cliente.getSenha().equals("$2a$10$alreadyHashed");
        verify(encoder, never()).encode(anyString());
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testMedicoPasswordHashing() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("$2a$10$hashedPassword");

        medicoService.salvar(medico);

        assert medico.getSenha().equals("$2a$10$hashedPassword");
        verify(encoder).encode("rawPassword");
        verify(medicoDao).save(medico);
    }

    @Test
    public void testMedicoPasswordAlreadyHashed() {
        Medico medico = new Medico();
        medico.setSenha("$2a$10$alreadyHashed");

        medicoService.salvar(medico);

        assert medico.getSenha().equals("$2a$10$alreadyHashed");
        verify(encoder, never()).encode(anyString());
        verify(medicoDao).save(medico);
    }
}
