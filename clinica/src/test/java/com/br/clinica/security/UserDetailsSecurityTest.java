package com.br.clinica.security;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;

public class UserDetailsSecurityTest {

    @Test
    public void testClienteDetailsIsEnabled() {
        Cliente cliente = new Cliente();

        cliente.setEnabled(true);
        ClienteDetails detailsEnabled = new ClienteDetails(cliente);
        assertTrue(detailsEnabled.isEnabled(), "ClienteDetails should be enabled when entity is enabled");

        cliente.setEnabled(false);
        ClienteDetails detailsDisabled = new ClienteDetails(cliente);
        assertFalse(detailsDisabled.isEnabled(), "ClienteDetails should be disabled when entity is disabled");
    }

    @Test
    public void testMedicoDetailsIsEnabled() {
        Medico medico = new Medico();

        medico.setEnabled(true);
        MedicoDetails detailsEnabled = new MedicoDetails(medico);
        assertTrue(detailsEnabled.isEnabled(), "MedicoDetails should be enabled when entity is enabled");

        medico.setEnabled(false);
        MedicoDetails detailsDisabled = new MedicoDetails(medico);
        assertFalse(detailsDisabled.isEnabled(), "MedicoDetails should be disabled when entity is disabled");
    }
}
