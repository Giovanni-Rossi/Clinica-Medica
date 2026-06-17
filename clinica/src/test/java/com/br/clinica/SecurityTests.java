package com.br.clinica;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class SecurityTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private IClienteDAO clienteDAO;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Test
    public void testPasswordIsHashedAndNotLeaked() {
        // Check if demo admin password is hashed in DB
        Cliente admin = clienteDAO.findByEmail("admin@ufscar.br");
        assertThat(admin).isNotNull();
        assertThat(admin.getSenha()).startsWith("$2a$"); // BCrypt prefix
        assertThat(encoder.matches("admin", admin.getSenha())).isTrue();

        // Check if password is leaked in API response
        // Note: The API is currently permitAll for /clientes
        ResponseEntity<String> response = restTemplate.getForEntity("/clientes", String.class);
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).doesNotContain("senha");
        assertThat(response.getBody()).doesNotContain(admin.getSenha());
    }
}
