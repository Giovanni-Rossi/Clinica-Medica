package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.impl.ClienteService;
import com.br.clinica.service.impl.MedicoService;

import org.mockito.ArgumentCaptor;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase
public class PasswordSecurityTest {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private MedicoService medicoService;

    @MockBean
    private IClienteDAO clienteDAO;

    @MockBean
    private IMedicoDAO medicoDAO;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Test
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintext123");

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDAO).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertTrue(encoder.matches("plaintext123", savedPassword), "Password should be hashed and match the plaintext");
        assertTrue(savedPassword.startsWith("$2a$") || savedPassword.startsWith("$2b$") || savedPassword.startsWith("$2y$"), "Password should have BCrypt prefix");
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setSenha("secretPass");

        medicoService.salvar(medico);

        ArgumentCaptor<Medico> captor = ArgumentCaptor.forClass(Medico.class);
        verify(medicoDAO).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertTrue(encoder.matches("secretPass", savedPassword), "Password should be hashed and match the plaintext");
        assertTrue(savedPassword.startsWith("$2a$") || savedPassword.startsWith("$2b$") || savedPassword.startsWith("$2y$"), "Password should have BCrypt prefix");
    }

    @Test
    public void testAlreadyHashedPasswordIsNotRehashed() {
        String hashed = encoder.encode("alreadyHashed");
        Cliente cliente = new Cliente();
        cliente.setSenha(hashed);

        clienteService.salvar(cliente);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDAO).save(captor.capture());

        assertTrue(captor.getValue().getSenha().equals(hashed), "Already hashed password should not be modified");
    }
}
