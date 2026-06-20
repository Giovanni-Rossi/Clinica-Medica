package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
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
	void testClienteSenhaJsonAccess() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setEmail("test@test.com");
		cliente.setSenha("secret123");

		String json = objectMapper.writeValueAsString(cliente);
		assertFalse(json.contains("senha"), "JSON should not contain 'senha' field");
		assertFalse(json.contains("secret123"), "JSON should not contain the actual password value");
	}

	@Test
	void testMedicoSenhaJsonAccess() throws Exception {
		Medico medico = new Medico();
		medico.setEmail("medico@test.com");
		medico.setSenha("secret456");

		String json = objectMapper.writeValueAsString(medico);
		assertFalse(json.contains("senha"), "JSON should not contain 'senha' field");
		assertFalse(json.contains("secret456"), "JSON should not contain the actual password value");
	}

}
