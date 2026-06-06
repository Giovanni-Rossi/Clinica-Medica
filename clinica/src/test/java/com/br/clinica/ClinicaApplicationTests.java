package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.domain.Cliente;
import com.br.clinica.service.spec.IClienteService;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ClinicaApplicationTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Autowired
	private IClienteService clienteService;

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Test
	void contextLoads() {
	}

	@Test
	void testPasswordIsHashedAndNotLeaked() {
		// The admin user is created in ClinicaApplication.demo
		Cliente admin = clienteService.buscarTodos().stream()
				.filter(c -> "admin@ufscar.br".equals(c.getEmail()))
				.findFirst()
				.orElse(null);

		assertNotNull(admin);
		// Verify password is hashed (BCrypt hashes start with $2a$ or $2b$)
		String hashedSenha = admin.getSenha();
		assertTrue(hashedSenha.startsWith("$2a$"));
		assertTrue(encoder.matches("admin", hashedSenha));

		// Verify password is NOT leaked in API response
		ResponseEntity<String> response = restTemplate.getForEntity("/clientes/" + admin.getId(), String.class);
		assertTrue(response.getStatusCode().is2xxSuccessful());
		String body = response.getBody();
		assertNotNull(body);

		// The "senha" field should be completely absent from the JSON output
		assertFalse(body.contains("\"senha\""), "Body should not contain 'senha' field: " + body);
		// The hashed password should also not be in the body
		assertFalse(body.contains(hashedSenha), "Body should not contain hashed password");
	}

}
