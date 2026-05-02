package com.br.clinica;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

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
public class PasswordSecurityTest {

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
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        String plainPassword = "password123";
        cliente.setSenha(plainPassword);

        clienteService.salvar(cliente);

        assertNotEquals(plainPassword, cliente.getSenha());
        verify(passwordEncoder).encode(plainPassword);
        verify(clienteDAO).save(cliente);
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        String plainPassword = "password123";
        medico.setSenha(plainPassword);

        medicoService.salvar(medico);

        assertNotEquals(plainPassword, medico.getSenha());
        verify(passwordEncoder).encode(plainPassword);
        verify(medicoDAO).save(medico);
    }
}
