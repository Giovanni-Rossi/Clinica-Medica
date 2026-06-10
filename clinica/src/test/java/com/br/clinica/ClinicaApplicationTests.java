package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@ActiveProfiles("test")
class ClinicaApplicationTests {

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Test
	void contextLoads() {
	}

	@Test
	void testPasswordIsHashedAndHidden() throws Exception {
		String rawPassword = "securePassword123";
		String hashedPassword = encoder.encode(rawPassword);

		assertTrue(encoder.matches(rawPassword, hashedPassword));
		assertNotEquals(rawPassword, hashedPassword);

		Cliente cliente = new Cliente();
		cliente.setSenha(hashedPassword);

		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(cliente);

		assertFalse(json.contains(rawPassword), "JSON should not contain raw password");
		assertFalse(json.contains(hashedPassword), "JSON should not contain hashed password due to WRITE_ONLY access");
	}

}
