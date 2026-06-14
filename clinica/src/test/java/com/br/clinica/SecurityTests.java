package com.br.clinica;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class SecurityTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private IClienteDAO clienteDAO;

    @Test
    public void testPasswordIsHashedAndNotExposed() {
        // Find admin user created by CommandLineRunner
        Cliente admin = clienteDAO.findByEmail("admin@ufscar.br");
        assertThat(admin).isNotNull();

        // This is EXPECTED TO FAIL initially
        assertThat(admin.getSenha()).startsWith("$2a$");

        // Verify JSON response does not contain password
        ResponseEntity<Cliente> response = restTemplate.getForEntity("/clientes/" + admin.getId(), Cliente.class);
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();

        // This is EXPECTED TO FAIL initially
        assertThat(response.getBody().getSenha()).isNull();
    }
}
