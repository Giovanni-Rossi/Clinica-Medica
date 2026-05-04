package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.br.clinica.service.spec.IClienteService;

@SpringBootTest
@ActiveProfiles("test")
public class PasswordSecurityTest {

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Test
    public void testPasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setEmail("test@test.com");
        cliente.setSenha("plaintextPassword");
        cliente.setcpf("12345678901");
        cliente.setNome("Test User");
        cliente.setTelefone("12345678");
        cliente.setSexo("M");
        cliente.setDataNascimento("01/01/2000");
        cliente.setPapel("USER");
        cliente.setEnabled(true);

        clienteService.salvar(cliente);

        Cliente savedCliente = clienteService.buscarPorcpf("12345678901");

        // This should fail if the password is not hashed
        assertTrue(passwordEncoder.matches("plaintextPassword", savedCliente.getSenha()), "Password should be hashed and match the plaintext one");
        assertTrue(savedCliente.getSenha().startsWith("$2a$"), "Password should be hashed with BCrypt");
    }
}
