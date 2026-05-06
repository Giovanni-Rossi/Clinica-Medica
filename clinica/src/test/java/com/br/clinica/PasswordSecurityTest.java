package com.br.clinica;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.br.clinica.domain.Cliente;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.spec.IClienteService;
import com.br.clinica.service.spec.IMedicoService;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class PasswordSecurityTest {

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private IMedicoService medicoService;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Test
    public void testClientePasswordIsHashed() {
        Cliente cliente = new Cliente();
        cliente.setEmail("test@cliente.com");
        cliente.setSenha("plaintextPassword");
        cliente.setcpf("12345678901");
        cliente.setNome("Test Cliente");
        cliente.setTelefone("12345678");
        cliente.setSexo("M");
        cliente.setDataNascimento("01/01/2000");
        cliente.setPapel("USER");
        cliente.setEnabled(true);

        clienteService.salvar(cliente);

        assertTrue(encoder.matches("plaintextPassword", cliente.getSenha()), "Password should be hashed and match plaintext");
        assertTrue(cliente.getSenha().startsWith("$2a$"), "Password should have BCrypt prefix");
    }

    @Test
    public void testMedicoPasswordIsHashed() {
        Medico medico = new Medico();
        medico.setEmail("test@medico.com");
        medico.setSenha("secretPassword");
        medico.setCRM("123456");
        medico.setNome("Test Medico");
        medico.setEspecialidade("Cardiology");
        medico.setPapel("ADMIN");
        medico.setEnabled(true);

        medicoService.salvar(medico);

        assertTrue(encoder.matches("secretPassword", medico.getSenha()), "Medico password should be hashed and match plaintext");
        assertTrue(medico.getSenha().startsWith("$2a$"), "Medico password should have BCrypt prefix");
    }
}
