package com.br.clinica.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.br.clinica.dao.IMedicoDAO;
import com.br.clinica.domain.Medico;
import com.br.clinica.service.spec.IMedicoService;

@Service
@Transactional(readOnly = false)
public class MedicoService implements IMedicoService{
	@Autowired
	private IMedicoDAO dao;

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Transactional(readOnly = true)
	public Medico buscarPorId(Long id) {
		return dao.findById(id.longValue());
	}

	@Transactional(readOnly = true)
	public List<Medico> buscarTodos() {
		return dao.findAll();
	}

	@Transactional(readOnly = true)
	public List<Medico> buscarPorEspecialidade(String especialidade) {
		return dao.findByEspecialidade(especialidade);
	}

	@Transactional(readOnly = true)
	public List<String> buscarEspecialidades(String especialidade) {
		return dao.findAllByEspecialidade(especialidade);
	}

	@Override
	public void salvar(Medico medico) {
		String senha = medico.getSenha();
		// Only hash if the password is not already a BCrypt hash.
		// BCrypt hashes typically start with $2a$, $2b$ or $2y$.
		if (senha != null && !senha.startsWith("$2a$") && !senha.startsWith("$2b$") && !senha.startsWith("$2y$")) {
			medico.setSenha(encoder.encode(senha));
		}
		dao.save(medico);

	}

	@Override
	public void excluir(Long id) {
		dao.deleteById(id);

	}

	@Override
	public boolean medicoTemConsultas(Long id) {
		return !dao.findById(id.longValue()).getConsultas().isEmpty();
	}
}
