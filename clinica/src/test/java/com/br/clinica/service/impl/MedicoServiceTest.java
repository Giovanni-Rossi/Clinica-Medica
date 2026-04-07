package com.br.clinica.service.impl;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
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
    public void shouldHashRawPasswordOnSave() {
        Medico medico = new Medico();
        medico.setSenha("rawPassword");

        when(encoder.encode("rawPassword")).thenReturn("hashedPassword");

        service.salvar(medico);

        verify(encoder).encode("rawPassword");
        verify(dao).save(medico);
        assert(medico.getSenha().equals("hashedPassword"));
    }

    @Test
    public void shouldNotDoubleHashOnSave() {
        String existingHash = "$2a$10$abcdefghijklmnopqrstuvwxyz01234567890123456789";
        Medico medico = new Medico();
        medico.setSenha(existingHash);

        service.salvar(medico);

        verify(encoder, never()).encode(anyString());
        verify(dao).save(medico);
        assert(medico.getSenha().equals(existingHash));
    }
}
