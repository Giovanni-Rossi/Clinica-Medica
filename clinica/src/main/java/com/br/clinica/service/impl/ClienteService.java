package com.br.clinica.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.br.clinica.dao.IClienteDAO;
import com.br.clinica.domain.Cliente;
import com.br.clinica.service.spec.IClienteService;

@Service
@Transactional(readOnly = false)
public class ClienteService implements IClienteService {
	@Autowired
	private IClienteDAO dao;

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Transactional(readOnly = true)
	public Cliente buscarPorId(Long id) {
		return dao.findById(id.longValue());
	}

	@Transactional(readOnly = true)
	public Cliente buscarPorcpf(String cpf) {
		return dao.findByCpf(cpf);
	}

	@Transactional(readOnly = true)
	public List<Cliente> buscarTodos() {
		return dao.findAll();
	}

	public void salvar(Cliente cliente) {
		String senha = cliente.getSenha();
		// Only hash if the password is not already a BCrypt hash.
		// BCrypt hashes typically start with $2a$, $2b$ or $2y$.
		if (senha != null && !senha.startsWith("$2a$") && !senha.startsWith("$2b$") && !senha.startsWith("$2y$")) {
			cliente.setSenha(encoder.encode(senha));
		}
		dao.save(cliente);
	}

	public void excluir(Long id) {
		dao.deleteById(id);
	}

}
