package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        cliente.setSenha("plaintext123");

        when(passwordEncoder.encode("plaintext123")).thenReturn("hashed123");

        clienteService.salvar(cliente);

        assertEquals("hashed123", cliente.getSenha());
        verify(clienteDao).save(cliente);
    }

    @Test
    public void shouldNotRehashClientePasswordIfAlreadyHashed() {
        String alreadyHashed = "$2a$10$hashedpassword";
        Cliente cliente = new Cliente();
        cliente.setSenha(alreadyHashed);

        clienteService.salvar(cliente);

        assertEquals(alreadyHashed, cliente.getSenha());
        verify(clienteDao).save(cliente);
    }

    @Test
    public void shouldHashMedicoPasswordOnSave() {
        Medico medico = new Medico();
        medico.setSenha("plaintext123");

        when(passwordEncoder.encode("plaintext123")).thenReturn("hashed123");

        medicoService.salvar(medico);

        assertEquals("hashed123", medico.getSenha());
        verify(medicoDao).save(medico);
    }
}
