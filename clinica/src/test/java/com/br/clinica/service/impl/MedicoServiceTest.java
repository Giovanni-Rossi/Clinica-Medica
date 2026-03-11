package com.br.clinica.service.impl;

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

import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Medico;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {

    @Mock
    private IMedicoDAO dao;

    @Mock
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private MedicoService service;

    @Test
    public void testSalvarHashesPassword() {
        Medico medico = new Medico();
        medico.setSenha("plaintext");

        when(encoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        service.salvar(medico);

        assertTrue(medico.getSenha().startsWith("$2a$"));
        verify(encoder).encode("plaintext");
        verify(dao).save(medico);
    }

    @Test
    public void testSalvarDoesNotRehash() {
        Medico medico = new Medico();
        String alreadyHashed = "$2a$10$alreadyhashed";
        medico.setSenha(alreadyHashed);

        service.salvar(medico);

        assertTrue(medico.getSenha().equals(alreadyHashed));
        verify(dao).save(medico);
    }
}
