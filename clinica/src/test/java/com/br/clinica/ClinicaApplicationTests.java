package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@ActiveProfiles("test")
class ClinicaApplicationTests {

	@Autowired
	private IClienteDAO clienteDAO;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Test
	void contextLoads() {
	}

	@Test
	void testPasswordIsHashedAndHidden() throws Exception {
		Cliente admin = clienteDAO.findByEmail("admin@ufscar.br");
		assertNotNull(admin);

		// Verify password is hashed (BCrypt hashes start with $2)
		assertTrue(admin.getSenha().startsWith("$2"), "Password should be hashed with BCrypt");
		assertTrue(passwordEncoder.matches("admin", admin.getSenha()), "Hashed password should match raw password");

		// Verify password is NOT in JSON serialization
		ObjectMapper mapper = new ObjectMapper();
		// Ignore hibernate lazy collections during serialization in test
		mapper.addMixIn(Object.class, HibernateLazyMixIn.class);

		String json = mapper.writeValueAsString(admin);
		assertFalse(json.contains("\"senha\""), "JSON should not contain password field");
	}

	@JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "consultas"})
	private abstract static class HibernateLazyMixIn {}
}
