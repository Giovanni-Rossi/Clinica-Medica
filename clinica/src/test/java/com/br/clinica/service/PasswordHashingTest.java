package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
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
    public void shouldHashClientePasswordOnSave() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plaintextPassword");
        // BCrypt hashes are exactly 60 characters long
        String hashedPassword = "$2a$10$123456789012345678901234567890123456789012345678901234";

        when(passwordEncoder.encode("plaintextPassword")).thenReturn(hashedPassword);

        clienteService.salvar(cliente);

        verify(passwordEncoder).encode("plaintextPassword");
        assertEquals(hashedPassword, cliente.getSenha());
        assertTrue(cliente.getSenha().startsWith("$2"));
        assertEquals(hashedPassword.length(), cliente.getSenha().length());
    }

    @Test
    public void shouldHashMedicoPasswordOnSave() {
        Medico medico = new Medico();
        medico.setSenha("plaintextPassword");
        String hashedPassword = "$2a$10$123456789012345678901234567890123456789012345678901234";

        when(passwordEncoder.encode("plaintextPassword")).thenReturn(hashedPassword);

        medicoService.salvar(medico);

        verify(passwordEncoder).encode("plaintextPassword");
        assertEquals(hashedPassword, medico.getSenha());
        assertTrue(medico.getSenha().startsWith("$2"));
        assertEquals(hashedPassword.length(), medico.getSenha().length());
    }
}
