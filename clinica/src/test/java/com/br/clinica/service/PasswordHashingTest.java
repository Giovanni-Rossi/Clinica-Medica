package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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
    public void testClientePasswordHashing() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        clienteService.salvar(cliente);

        verify(passwordEncoder).encode("plaintext");
        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testMedicoPasswordHashing() {
        Medico medico = new Medico();
        medico.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        medicoService.salvar(medico);

        verify(passwordEncoder).encode("plaintext");
        assertTrue(medico.getSenha().startsWith("$2a$"));
        verify(medicoDao).save(medico);
    }
}
