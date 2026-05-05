package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.spec.IClienteService;
import com.br.clinica.service.spec.IMedicoService;

@SpringBootTest
@ActiveProfiles("test")
public class PasswordSecurityTest {

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private IMedicoService medicoService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Test
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setNome("Test Cliente");
        cliente.setEmail("cliente@test.com");
        cliente.setSenha("password123");
        cliente.setcpf("123.456.789-00");
        cliente.setDataNascimento("01/01/2000");
        cliente.setSexo("M");
        cliente.setTelefone("12345678");
        cliente.setPapel("CLIENTE");
        cliente.setEnabled(true);

        clienteService.salvar(cliente);

        Cliente savedCliente = clienteService.buscarPorcpf("123.456.789-00");
        assertTrue(passwordEncoder.matches("password123", savedCliente.getSenha()), "Password should match");
        assertTrue(savedCliente.getSenha().startsWith("$2a$"), "Password should be BCrypt hashed");
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setNome("Test Medico");
        medico.setEmail("medico@test.com");
        medico.setSenha("password123");
        medico.setCRM("123456");
        medico.setEspecialidade("Cardiologia");
        medico.setPapel("MEDICO");
        medico.setEnabled(true);

        medicoService.salvar(medico);

        Medico savedMedico = medicoService.buscarPorId(medico.getId());
        assertTrue(passwordEncoder.matches("password123", savedMedico.getSenha()), "Password should match");
        assertTrue(savedMedico.getSenha().startsWith("$2a$"), "Password should be BCrypt hashed");
    }
}
