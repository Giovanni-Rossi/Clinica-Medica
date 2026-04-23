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
@Transactional(readOnly=false)
public class ClienteService implements IClienteService {
	@Autowired
	private IClienteDAO dao;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Transactional(readOnly=true)
	public Cliente buscarPorId(Long id) {
		return dao.findById(id.longValue());
	}

	@Transactional(readOnly=true)
	public Cliente buscarPorcpf(String cpf) {
		return dao.findByCpf(cpf);
	}

	@Transactional(readOnly=true)
	public List<Cliente> buscarTodos() {
		return dao.findAll();
	}

	public void salvar(Cliente cliente) {
		String password = cliente.getSenha();
		// Secure password handling: Hash the password using BCrypt if it's not already hashed.
		// BCrypt hashes typically start with $2a$, $2b$, or $2y$.
		if (password != null && !password.startsWith("$2a$") && !password.startsWith("$2b$") && !password.startsWith("$2y$")) {
			cliente.setSenha(passwordEncoder.encode(password));
		}
		dao.save(cliente);
	}

	public void excluir(Long id) {
		dao.deleteById(id);
	}

}
