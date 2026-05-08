package com.br.clinica.controller;

import java.io.IOException;
import java.util.List;

import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.br.clinica.domain.Cliente;
import com.br.clinica.service.spec.IClienteService;

@RestController
@CrossOrigin(origins = "*")
public class ClienteController {

	@Autowired
	private IClienteService service;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	private boolean isJSONValid(String jsonInString) {
		try {
			return new ObjectMapper().readTree(jsonInString) != null;
		}catch(IOException e) {
			return false;
		}
	}

	private void parse(Cliente cliente, JSONObject json) {
		Object id = json.get("id");
		if(id != null) {
			if (id instanceof Integer) {
				cliente.setId( ( (Integer) id).longValue());
			}else {
				cliente.setId(((Long) id));
			}
		}

		cliente.setEmail((String) json.get("email"));
		// Do not set password here to avoid accidental overwrites or plaintext handling
		cliente.setcpf((String) json.get("cpf"));
		cliente.setNome((String) json.get("nome"));
		cliente.setTelefone((String) json.get("telefone"));
		cliente.setSexo((String) json.get("sexo"));
		cliente.setDataNascimento((String) json.get("dataNascimento"));
		// Secure role assignment by removing 'papel' from JSON parsing to prevent privilege escalation

	}

	@GetMapping(path = "/clientes")
	public ResponseEntity<List<Cliente>> lista(){
		List<Cliente> lista = service.buscarTodos();
		if(lista.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(lista);
	}

	@GetMapping(path = "/clientes/{id}")
	public ResponseEntity<Cliente> lista(@PathVariable("id") long id){
		Cliente cliente = service.buscarPorId(id);
		if(cliente == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(cliente);
	}

	@PostMapping(path = "/clientes")
	@ResponseBody
	public ResponseEntity<Cliente> cria(@RequestBody JSONObject json){
		try {
			if(isJSONValid(json.toJSONString())) {
				Cliente cliente = new Cliente();
				parse(cliente, json);

				// Handle password securely
				String rawPassword = (String) json.get("senha");
				if (rawPassword != null && !rawPassword.isBlank()) {
					cliente.setSenha(passwordEncoder.encode(rawPassword));
				}

				// Assign safe default role on creation
				cliente.setPapel("ROLE_CLIENTE");
				cliente.setEnabled(true);
				service.salvar(cliente);
				return ResponseEntity.ok(cliente);
			}else {
				return ResponseEntity.badRequest().body(null);
			}
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(null);
		}
	}

	@PutMapping(path = "/clientes/{id}")
	public ResponseEntity<Cliente> atualiza(@PathVariable("id") long id, @RequestBody JSONObject json){
		try {
			if (isJSONValid(json.toJSONString())) {
				Cliente cliente = service.buscarPorId(id);
				if (cliente == null) {
					return ResponseEntity.notFound().build();
				}else {
					parse(cliente, json);

					// Update password only if provided
					String rawPassword = (String) json.get("senha");
					if (rawPassword != null && !rawPassword.isBlank()) {
						cliente.setSenha(passwordEncoder.encode(rawPassword));
					}

					cliente.setId(id);
					service.salvar(cliente);
					return ResponseEntity.ok(cliente);
				}
			}else {
				return ResponseEntity.badRequest().body(null);
			}
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(null);
		}
	}

	@DeleteMapping(path = "/clientes/{id}")
	public ResponseEntity<Boolean> remove(@PathVariable("id")long id){
		Cliente cliente = service.buscarPorId(id);
		if (cliente == null) {
			return ResponseEntity.notFound().build();
		}else {
			service.excluir(id);
			return ResponseEntity.noContent().build();
		}
	}
}
