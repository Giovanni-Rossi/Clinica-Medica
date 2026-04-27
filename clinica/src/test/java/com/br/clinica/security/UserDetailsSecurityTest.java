package com.br.clinica.security;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;

public class UserDetailsSecurityTest {

    @Test
    public void testClienteDetailsIsEnabled() {
        Cliente cliente = new Cliente();
        cliente.setEnabled(true);
        UserDetails details = new ClienteDetails(cliente);
        assertTrue(details.isEnabled(), "UserDetails should be enabled when entity is enabled");

        cliente.setEnabled(false);
        details = new ClienteDetails(cliente);
        assertFalse(details.isEnabled(), "UserDetails should be disabled when entity is disabled");
    }

    @Test
    public void testMedicoDetailsIsEnabled() {
        Medico medico = new Medico();
        medico.setEnabled(true);
        UserDetails details = new MedicoDetails(medico);
        assertTrue(details.isEnabled(), "UserDetails should be enabled when entity is enabled");

        medico.setEnabled(false);
        details = new MedicoDetails(medico);
        assertFalse(details.isEnabled(), "UserDetails should be disabled when entity is disabled");
    }
}
