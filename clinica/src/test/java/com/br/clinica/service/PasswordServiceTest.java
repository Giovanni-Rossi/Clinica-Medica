package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.lenient;

import org.junit.jupiter.api.BeforeEach;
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

    private BCryptPasswordEncoder realEncoder = new BCryptPasswordEncoder();

    @BeforeEach
    public void setup() {
        // Use lenient because not all tests will call encode() (e.g., testNoRehashing)
        lenient().when(encoder.encode(anyString())).thenAnswer(invocation -> {
            return realEncoder.encode((String) invocation.getArgument(0));
        });
    }

    @Test
    public void testClientePasswordHashing() {
        Cliente cliente = new Cliente();
        cliente.setSenha("raw_password");

        clienteService.salvar(cliente);

        assertTrue(cliente.getSenha().startsWith("$2a$") || cliente.getSenha().startsWith("$2b$") || cliente.getSenha().startsWith("$2y$"));
        assertNotEquals("raw_password", cliente.getSenha());
    }

    @Test
    public void testMedicoPasswordHashing() {
        Medico medico = new Medico();
        medico.setSenha("raw_password");

        medicoService.salvar(medico);

        assertTrue(medico.getSenha().startsWith("$2a$") || medico.getSenha().startsWith("$2b$") || medico.getSenha().startsWith("$2y$"));
        assertNotEquals("raw_password", medico.getSenha());
    }

    @Test
    public void testNoRehashing() {
        String alreadyHashed = "$2a$10$8.UnS3GZ7.H7A.A.A.A.A.A.A.A.A.A.A.A.A.A.A.A.A.A.A.A.";

        Cliente cliente = new Cliente();
        cliente.setSenha(alreadyHashed);

        clienteService.salvar(cliente);

        // Should NOT be changed if it's already a BCrypt hash
        assertEquals(alreadyHashed, cliente.getSenha());
    }
}
