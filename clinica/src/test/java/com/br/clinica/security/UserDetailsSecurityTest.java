package com.br.clinica.security;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;

@ExtendWith(MockitoExtension.class)
public class UserDetailsSecurityTest {

    @Mock
    private Cliente cliente;

    @Mock
    private Medico medico;

    @Test
    public void testClienteDetailsRespectsEnabledStatus() {
        ClienteDetails details = new ClienteDetails(cliente);

        when(cliente.isEnabled()).thenReturn(true);
        assertTrue(details.isEnabled(), "ClienteDetails should be enabled when entity is enabled");

        when(cliente.isEnabled()).thenReturn(false);
        assertFalse(details.isEnabled(), "ClienteDetails should be disabled when entity is disabled");
    }

    @Test
    public void testMedicoDetailsRespectsEnabledStatus() {
        MedicoDetails details = new MedicoDetails(medico);

        when(medico.isEnabled()).thenReturn(true);
        assertTrue(details.isEnabled(), "MedicoDetails should be enabled when entity is enabled");

        when(medico.isEnabled()).thenReturn(false);
        assertFalse(details.isEnabled(), "MedicoDetails should be disabled when entity is disabled");
    }
}
