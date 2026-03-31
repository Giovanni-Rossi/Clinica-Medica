package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintextPassword");

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertTrue(passwordEncoder.matches("plaintextPassword", savedPassword));
        assertTrue(savedPassword.startsWith("$2a$"));
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setSenha("plaintextPassword");

        medicoService.salvar(medico);

        ArgumentCaptor<Medico> captor = ArgumentCaptor.forClass(Medico.class);
        verify(medicoDao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertTrue(passwordEncoder.matches("plaintextPassword", savedPassword));
        assertTrue(savedPassword.startsWith("$2a$"));
    }

    @Test
    public void testAlreadyHashedPasswordIsNotRehashed() {
        String existingHash = passwordEncoder.encode("existingPassword");
        Cliente cliente = new Cliente();
        cliente.setSenha(existingHash);

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertTrue(savedPassword.equals(existingHash));
    }
}
