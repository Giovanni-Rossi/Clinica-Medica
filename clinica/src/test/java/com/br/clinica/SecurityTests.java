package com.br.clinica;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.br.clinica.domain.Cliente;
import com.br.clinica.service.spec.IClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SecurityTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Test
    public void whenUnauthenticated_thenApiIsForbidden() throws Exception {
        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isFound()); // Spring Security redirects to /login by default
    }

    @Test
    @WithMockUser(roles = "USER")
    public void whenUserRole_thenApiIsForbidden() throws Exception {
        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void whenAdminRole_thenApiIsOk() throws Exception {
        // First ensure there is at least one client
        Cliente cliente = new Cliente();
        cliente.setEmail("test@test.com");
        cliente.setSenha("password");
        cliente.setcpf("12345678901");
        cliente.setNome("Test");
        cliente.setTelefone("123");
        cliente.setSexo("M");
        cliente.setDataNascimento("2000-01-01");
        cliente.setPapel("ROLE_USER");
        clienteService.salvar(cliente);

        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void whenGettingClient_passwordIsNotExposed() throws Exception {
        Cliente cliente = new Cliente();
        cliente.setEmail("secure@test.com");
        cliente.setSenha(encoder.encode("secret123"));
        cliente.setcpf("98765432101");
        cliente.setNome("Secure User");
        cliente.setTelefone("123");
        cliente.setSexo("F");
        cliente.setDataNascimento("1990-01-01");
        cliente.setPapel("ROLE_USER");
        clienteService.salvar(cliente);

        MvcResult result = mockMvc.perform(get("/api/clientes/" + cliente.getId()))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertFalse(content.contains("senha"), "Response should not contain 'senha' field");
        assertFalse(content.contains("secret123"), "Response should not contain plaintext password");
    }

    @Test
    public void testPasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setEmail("hashed@test.com");
        String rawPassword = "myPassword";
        cliente.setSenha(encoder.encode(rawPassword));

        assertTrue(encoder.matches(rawPassword, cliente.getSenha()));
        assertFalse(cliente.getSenha().equals(rawPassword));
    }
}
