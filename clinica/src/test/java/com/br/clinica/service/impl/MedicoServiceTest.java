package com.br.clinica.service.impl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private MedicoService service;

    @Test
    public void shouldHashPasswordWhenSaving() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword");

        String hashedPassword = "$2a$10$hashedPassword60charsLongExpectedByRegexPattern123456";
        when(passwordEncoder.encode("rawPassword")).thenReturn(hashedPassword);

        service.salvar(medico);

        ArgumentCaptor<Medico> captor = ArgumentCaptor.forClass(Medico.class);
        verify(dao).save(captor.capture());

        String savedPassword = captor.getValue().getSenha();
        assertEquals(hashedPassword, savedPassword);
        assertTrue(savedPassword.startsWith("$2"));
        assertEquals(60, savedPassword.length());
    }

    @Test
    public void shouldNotHashIfAlreadyHashed() {
        Medico medico = new Medico();
        String alreadyHashed = "$2a$10$hashedPassword60charsLongExpectedByRegexPattern123456";
        medico.setSenha(alreadyHashed);

        service.salvar(medico);

        ArgumentCaptor<Medico> captor = ArgumentCaptor.forClass(Medico.class);
        verify(dao).save(captor.capture());
        assertEquals(alreadyHashed, captor.getValue().getSenha());
    }
}
