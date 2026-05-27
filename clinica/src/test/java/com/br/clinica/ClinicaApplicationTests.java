package com.br.clinica;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.json.simple.JSONObject;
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
@ActiveProfiles("test")
@AutoConfigureMockMvc
class ClinicaApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private IClienteService clienteService;

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Test
	void contextLoads() {
	}

	@Test
	void shouldHashPasswordOnCreationAndHideInResponse() throws Exception {
		JSONObject json = new JSONObject();
		json.put("nome", "Teste Hashing");
		json.put("email", "teste@hashing.com");
		json.put("senha", "secret123");
		json.put("cpf", "123.456.789-00");
		json.put("telefone", "11999999999");
		json.put("sexo", "M");
		json.put("dataNascimento", "01/01/2000");
		json.put("papel", "ROLE_CLIENTE");

		MvcResult result = mockMvc.perform(post("/clientes")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json.toJSONString()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.senha").doesNotExist()) // Verify it's not in response
				.andReturn();

		String content = result.getResponse().getContentAsString();
		ObjectMapper mapper = new ObjectMapper();
		Cliente created = mapper.readValue(content, Cliente.class);

		Cliente fromDb = clienteService.buscarPorId(created.getId());
		assertThat(encoder.matches("secret123", fromDb.getSenha())).isTrue();
		assertThat(fromDb.getSenha()).isNotEqualTo("secret123");
	}

	@Test
	void shouldNotLeakPasswordOnGet() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setNome("Teste Leak");
		cliente.setEmail("teste@leak.com");
		cliente.setSenha(encoder.encode("secret123"));
		cliente.setcpf("123.456.789-01");
		cliente.setTelefone("11999999999");
		cliente.setSexo("F");
		cliente.setDataNascimento("01/01/2000");
		cliente.setPapel("ROLE_CLIENTE");
		clienteService.salvar(cliente);

		mockMvc.perform(get("/clientes/" + cliente.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.senha").doesNotExist());
	}

	@Test
	void shouldNotOverwritePasswordWithNullOnUpdate() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setNome("Teste Update");
		cliente.setEmail("teste@update.com");
		String originalHash = encoder.encode("secret123");
		cliente.setSenha(originalHash);
		cliente.setcpf("123.456.789-02");
		cliente.setTelefone("11999999999");
		cliente.setSexo("M");
		cliente.setDataNascimento("01/01/2000");
		cliente.setPapel("ROLE_CLIENTE");
		clienteService.salvar(cliente);

		JSONObject json = new JSONObject();
		json.put("nome", "Teste Update Updated");
		// No password field in JSON

		mockMvc.perform(put("/clientes/" + cliente.getId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(json.toJSONString()))
				.andExpect(status().isOk());

		Cliente updatedFromDb = clienteService.buscarPorId(cliente.getId());
		assertThat(updatedFromDb.getSenha()).isEqualTo(originalHash);
		assertThat(updatedFromDb.getNome()).isEqualTo("Teste Update Updated");
	}
}
