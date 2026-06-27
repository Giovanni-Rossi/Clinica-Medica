package com.br.clinica;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.br.clinica.domain.Cliente;
import com.br.clinica.service.spec.IClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ClinicaApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private IClienteService clienteService;

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void testPasswordHashingAndSerialization() throws Exception {
		// 1. Create a new cliente via API
		String clienteJson = "{\"email\":\"test@test.com\",\"senha\":\"password123\",\"cpf\":\"222.222.222-22\",\"nome\":\"Test User\",\"telefone\":\"123456789\",\"sexo\":\"Feminino\",\"dataNascimento\":\"01/01/1990\"}";

		MvcResult result = mockMvc.perform(post("/clientes")
				.contentType(MediaType.APPLICATION_JSON)
				.content(clienteJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.senha").doesNotExist()) // Verify password is NOT in response
				.andReturn();

		String content = result.getResponse().getContentAsString();
		Cliente createdCliente = objectMapper.readValue(content, Cliente.class);
		Long id = createdCliente.getId();

		// 2. Verify in database that password is hashed
		Cliente dbCliente = clienteService.buscarPorId(id);
		assertThat(dbCliente.getSenha()).isNotEqualTo("password123");
		assertThat(encoder.matches("password123", dbCliente.getSenha())).isTrue();

		// 3. Verify GET /clientes/{id} also hides password
		mockMvc.perform(get("/clientes/" + id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.senha").doesNotExist());
	}

}
