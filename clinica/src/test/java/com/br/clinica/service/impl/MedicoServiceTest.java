package com.br.clinica.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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
    private MedicoService medicoService;

    @Test
    public void whenSavingMedico_passwordShouldBeHashed() {
        Medico medico = new Medico();
        medico.setSenha("plaintext");

        when(passwordEncoder.encode("plaintext")).thenReturn("$2a$10$hashedpassword60charslonglonglonglonglonglonglonglonglong");
        when(dao.save(any(Medico.class))).thenAnswer(i -> i.getArguments()[0]);

        medicoService.salvar(medico);

        ArgumentCaptor<Medico> medicoCaptor = ArgumentCaptor.forClass(Medico.class);
        verify(dao).save(medicoCaptor.capture());
        verify(passwordEncoder).encode("plaintext");
        assertEquals("$2a$10$hashedpassword60charslonglonglonglonglonglonglonglonglong", medicoCaptor.getValue().getSenha());
    }
}
