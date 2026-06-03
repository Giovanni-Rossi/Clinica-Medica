package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.dao.IMedicoDAO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.annotation.JsonInclude;

@SpringBootTest
@ActiveProfiles("test")
class ClinicaApplicationTests {

    @Autowired
    private IClienteDAO clienteDAO;

    @Autowired
    private IMedicoDAO medicoDAO;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void testDemoUsersHaveHashedPasswords() {
        Cliente admin = clienteDAO.findByEmail("admin@ufscar.br");
        assertNotNull(admin);
        assertTrue(encoder.matches("admin", admin.getSenha()), "Admin password should match hashed 'admin'");
        assertTrue(admin.getSenha().startsWith("$2a$"), "Admin password should be a BCrypt hash");

        Medico medico = medicoDAO.findByEmail("luis@medico.br");
        assertNotNull(medico);
        assertTrue(encoder.matches("senha", medico.getSenha()), "Medico password should match hashed 'senha'");
        assertTrue(medico.getSenha().startsWith("$2a$"), "Medico password should be a BCrypt hash");
    }

    @Test
    void testPasswordIsWriteOnlyInJsonSerialization() throws Exception {
        Cliente cliente = new Cliente();
        cliente.setEmail("test@leak.com");
        cliente.setSenha("secret123");
        cliente.setNome("Test Leak");
        cliente.setcpf("222.222.222-22");
        cliente.setTelefone("123");
        cliente.setSexo("M");
        cliente.setDataNascimento("01/01/1990");
        cliente.setPapel("ROLE_USER");

        String json = objectMapper.writeValueAsString(cliente);
        assertFalse(json.contains("senha"), "JSON should not contain 'senha' field");
        assertFalse(json.contains("secret123"), "JSON should not contain plaintext password");

        Medico medico = new Medico();
        medico.setEmail("med@leak.com");
        medico.setSenha("medsecret");
        medico.setNome("Med Leak");
        medico.setCRM("12345");
        medico.setEspecialidade("GENERAL");
        medico.setPapel("ROLE_USER");

        String medicoJson = objectMapper.writeValueAsString(medico);
        assertFalse(medicoJson.contains("senha"), "Medico JSON should not contain 'senha' field");
        assertFalse(medicoJson.contains("medsecret"), "Medico JSON should not contain plaintext password");
    }
}
