package com.br.clinica.service;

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
    private IClienteDAO clienteDao;

    @Mock
    private IMedicoDAO medicoDao;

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

        // Verify that the password was hashed
        assertTrue(cliente.getSenha().startsWith("$2a$") || cliente.getSenha().startsWith("$2b$") || cliente.getSenha().startsWith("$2y$"));
        assertTrue(passwordEncoder.matches("raw_password", cliente.getSenha()));
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testMedicoPasswordHashing() {
        Medico medico = new Medico();
        medico.setSenha("raw_password");

        medicoService.salvar(medico);

        // Verify that the password was hashed
        assertTrue(medico.getSenha().startsWith("$2a$") || medico.getSenha().startsWith("$2b$") || medico.getSenha().startsWith("$2y$"));
        assertTrue(passwordEncoder.matches("raw_password", medico.getSenha()));
        verify(medicoDao).save(medico);
    }

    @Test
    public void testAlreadyHashedPasswordNotRehashed() {
        String hashed = passwordEncoder.encode("secret");
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        // Verify that the password was NOT re-hashed
        assertTrue(cliente.getSenha().equals(hashed));
    }
}
