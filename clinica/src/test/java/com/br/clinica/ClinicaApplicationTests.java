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
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@ActiveProfiles("test")
class ClinicaApplicationTests {

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void testPasswordHashing() {
		String rawPassword = "password123";
		String encodedPassword = encoder.encode(rawPassword);
		assertTrue(encoder.matches(rawPassword, encodedPassword));
	}

	@Test
	void testClientePasswordNotLeaked() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setSenha("secret");
		String json = objectMapper.writeValueAsString(cliente);
		assertFalse(json.contains("senha"), "JSON should not contain password field: " + json);
	}

	@Test
	void testMedicoPasswordNotLeaked() throws Exception {
		Medico medico = new Medico();
		medico.setSenha("secret");
		String json = objectMapper.writeValueAsString(medico);
		assertFalse(json.contains("senha"), "JSON should not contain password field: " + json);
	}

}
