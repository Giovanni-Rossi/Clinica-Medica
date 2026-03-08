package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Medico;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {

    @Mock
    private IMedicoDAO dao;

    @Spy
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @InjectMocks
    private MedicoService medicoService;

    @Test
    public void testSalvarHashesPassword() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword");

        medicoService.salvar(medico);

        assertNotEquals("rawPassword", medico.getSenha());
        verify(passwordEncoder).encode("rawPassword");
        verify(dao).save(medico);
    }

    @Test
    public void testSalvarDoesNotRehashPassword() {
        String hashed = passwordEncoder.encode("rawPassword");
        Medico medico = new Medico();
        medico.setSenha(hashed);

        medicoService.salvar(medico);

        assertEquals(hashed, medico.getSenha());
    }
}
