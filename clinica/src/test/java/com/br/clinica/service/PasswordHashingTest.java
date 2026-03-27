package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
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
    public void testClientePasswordHashing() {
        Cliente cliente = new Cliente();
        cliente.setSenha("raw_password");

        clienteService.salvar(cliente);

        assertNotEquals("raw_password", cliente.getSenha());
        assertTrue(cliente.getSenha().startsWith("$2a$"));
        verify(clienteDAO).save(cliente);
    }

    @Test
    public void testMedicoPasswordHashing() {
        Medico medico = new Medico();
        medico.setSenha("raw_password");

        medicoService.salvar(medico);

        assertNotEquals("raw_password", medico.getSenha());
        assertTrue(medico.getSenha().startsWith("$2a$"));
        verify(medicoDAO).save(medico);
    }

    @Test
    public void testClienteNoDoubleHashing() {
        String hashed = passwordEncoder.encode("raw_password");
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().equals(hashed));
        verify(clienteDAO).save(cliente);
    }

    @Test
    public void testMedicoNoDoubleHashing() {
        String hashed = passwordEncoder.encode("raw_password");
        Medico medico = new Medico();
        medico.setSenha(hashed);

        medicoService.salvar(medico);

        assertTrue(medico.getSenha().equals(hashed));
        verify(medicoDAO).save(medico);
    }
}
