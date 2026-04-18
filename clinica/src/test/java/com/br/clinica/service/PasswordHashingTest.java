package com.br.clinica.service;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.any;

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
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setSenha("plainPassword");

        when(encoder.encode("plainPassword")).thenReturn("hashedPassword");

        clienteService.salvar(cliente);

        assert(cliente.getSenha().equals("hashedPassword"));
        verify(encoder).encode("plainPassword");
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testClientePasswordIsNotHashedIfAlreadyBCrypt() {
        Cliente cliente = new Cliente();
        String alreadyHashed = "$2a$10$alreadyhashed";
        cliente.setSenha(alreadyHashed);

        clienteService.salvar(cliente);

        assert(cliente.getSenha().equals(alreadyHashed));
        verify(encoder, never()).encode(anyString());
        verify(clienteDao).save(cliente);
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setSenha("plainPassword");

        when(encoder.encode("plainPassword")).thenReturn("hashedPassword");

        medicoService.salvar(medico);

        assert(medico.getSenha().equals("hashedPassword"));
        verify(encoder).encode("plainPassword");
        verify(medicoDao).save(medico);
    }

    @Test
    public void testMedicoPasswordIsNotHashedIfAlreadyBCrypt() {
        Medico medico = new Medico();
        String alreadyHashed = "$2b$10$alreadyhashed";
        medico.setSenha(alreadyHashed);

        medicoService.salvar(medico);

        assert(medico.getSenha().equals(alreadyHashed));
        verify(encoder, never()).encode(anyString());
        verify(medicoDao).save(medico);
    }
}
