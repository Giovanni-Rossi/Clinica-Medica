package com.br.clinica.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.impl.MedicoService;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {

    @Mock
    private IMedicoDAO dao;

    @Mock
    private BCryptPasswordEncoder encoder;

    @InjectMocks
    private MedicoService service;

    @Test
    public void shouldHashPasswordWhenSaving() {
        Medico medico = new Medico();
        medico.setSenha("plaintext");

        when(encoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword");

        service.salvar(medico);

        assertTrue(medico.getSenha().startsWith("$2"));
        verify(encoder).encode("plaintext");
        verify(dao).save(medico);
    }

    @Test
    public void shouldNotRehashAlreadyHashedPassword() {
        String hashed = "$2a$10$alreadyhashed";
        Medico medico = new Medico();
        medico.setSenha(hashed);

        service.salvar(medico);

        verify(encoder, never()).encode(anyString());
        verify(dao).save(medico);
    }
}
