package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@ActiveProfiles("test")
class ClinicaApplicationTests {

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void testPasswordNotSerialized() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setNome("Test User");
		cliente.setSenha("secret123");

		String json = objectMapper.writeValueAsString(cliente);

		assertFalse(json.contains("secret123"), "Password should not be leaked in JSON");
		assertFalse(json.contains("senha"), "Password field should not be present in JSON");
	}

}
