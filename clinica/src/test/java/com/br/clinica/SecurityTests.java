package com.br.clinica;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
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

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SecurityTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private IClienteDAO clienteDAO;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Test
    public void testPasswordHashingAndJsonSecurity() throws Exception {
        JSONObject json = new JSONObject();
        json.put("nome", "Test User");
        json.put("email", "test@user.com");
        json.put("senha", "password123");
        json.put("cpf", "222.222.222-22");
        json.put("telefone", "123456789");
        json.put("sexo", "F");
        json.put("dataNascimento", "01/01/1990");
        json.put("papel", "ROLE_ADMIN"); // Attempting mass assignment

        MvcResult result = mockMvc.perform(post("/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json.toJSONString()))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("password123"))))
                .andExpect(content().string(not(containsString("senha"))))
                .andReturn();

        // Verify in DB
        Cliente savedClient = clienteDAO.findByEmail("test@user.com");
        assertTrue(encoder.matches("password123", savedClient.getSenha()), "Password should be hashed and match original");
        assertTrue(savedClient.getSenha().startsWith("$2a$"), "Password should be a BCrypt hash");

        // Verify mass assignment protection
        assertEquals("ROLE_USER", savedClient.getPapel(), "Role should be ROLE_USER, not ROLE_ADMIN");
    }
}
