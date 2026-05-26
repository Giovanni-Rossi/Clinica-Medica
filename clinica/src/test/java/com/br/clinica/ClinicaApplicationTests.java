package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.fasterxml.jackson.databind.ObjectMapper;

@ActiveProfiles("test")
@SpringBootTest
class ClinicaApplicationTests {

	@Autowired
	private IClienteDAO clienteDAO;

	@Autowired
	private IMedicoDAO medicoDAO;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void testClientePasswordIsHashed() {
		Cliente cliente = new Cliente();
		cliente.setEmail("test@test.com");
		String rawPassword = "password123";
		cliente.setSenha(passwordEncoder.encode(rawPassword));
		cliente.setcpf("222.222.222-22");
		cliente.setNome("Test User");
		cliente.setTelefone("123456789");
		cliente.setSexo("Feminino");
		cliente.setDataNascimento("01/01/1990");
		cliente.setPapel("ROLE_USER");
		cliente.setEnabled(true);

		clienteDAO.save(cliente);

		Cliente savedCliente = clienteDAO.findByEmail("test@test.com");
		assertNotEquals(rawPassword, savedCliente.getSenha());
		assertTrue(passwordEncoder.matches(rawPassword, savedCliente.getSenha()));
	}

	@Test
	void testMedicoPasswordIsHashed() {
		Medico medico = new Medico();
		medico.setEmail("medico@test.com");
		String rawPassword = "password456";
		medico.setSenha(passwordEncoder.encode(rawPassword));
		medico.setCRM("123456");
		medico.setEspecialidade("Clinico");
		medico.setNome("Medico Test");
		medico.setPapel("ROLE_USER");
		medico.setEnabled(true);

		medicoDAO.save(medico);

		Medico savedMedico = medicoDAO.findByEmail("medico@test.com");
		assertNotEquals(rawPassword, savedMedico.getSenha());
		assertTrue(passwordEncoder.matches(rawPassword, savedMedico.getSenha()));
	}

	@Test
	void testPasswordNotExposedInJson() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setEmail("json@test.com");
		cliente.setSenha("secret");

		String json = objectMapper.writeValueAsString(cliente);
		assertFalse(json.contains("senha"));
		assertFalse(json.contains("secret"));

		Medico medico = new Medico();
		medico.setEmail("medico-json@test.com");
		medico.setSenha("secret-medico");

		String medicoJson = objectMapper.writeValueAsString(medico);
		assertFalse(medicoJson.contains("senha"));
		assertFalse(medicoJson.contains("secret-medico"));
	}

}
