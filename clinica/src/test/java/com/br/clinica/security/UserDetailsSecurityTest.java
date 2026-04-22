package com.br.clinica.security;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;

public class UserDetailsSecurityTest {

    @Test
    public void testClienteIsEnabled() {
        Cliente cliente = new Cliente();
        cliente.setEnabled(true);
        ClienteDetails details = new ClienteDetails(cliente);
        assertTrue(details.isEnabled());

        cliente.setEnabled(false);
        assertFalse(details.isEnabled());
    }

    @Test
    public void testMedicoIsEnabled() {
        Medico medico = new Medico();
        medico.setEnabled(true);
        MedicoDetails details = new MedicoDetails(medico);
        assertTrue(details.isEnabled());

        medico.setEnabled(false);
        assertFalse(details.isEnabled());
    }
}
