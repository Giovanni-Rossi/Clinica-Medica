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
import com.br.clinica.service.impl.ClienteService;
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

		if (json.get("email") != null) cliente.setEmail((String) json.get("email"));
		if (json.get("senha") != null) cliente.setSenha((String) json.get("senha"));
		if (json.get("cpf") != null) cliente.setcpf((String) json.get("cpf"));
		if (json.get("nome") != null) cliente.setNome((String) json.get("nome"));
		if (json.get("telefone") != null) cliente.setTelefone((String) json.get("telefone"));
		if (json.get("sexo") != null) cliente.setSexo((String) json.get("sexo"));
		if (json.get("dataNascimento") != null) cliente.setDataNascimento((String) json.get("dataNascimento"));
		// Removal of role modification through JSON to prevent privilege escalation
		// cliente.setPapel((String) json.get("papel"));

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
				// Secure password hashing
				cliente.setSenha(passwordEncoder.encode(cliente.getSenha()));
				// Assign default role
				cliente.setPapel("ROLE_CLIENTE");
				cliente.setEnabled(true);
				service.salvar(cliente);
				return ResponseEntity.ok(cliente);
			}else {
				return ResponseEntity.badRequest().body(null);
			}
		}catch(Exception e) {
			// Removed e.printStackTrace() to prevent information leakage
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
					cliente.setId(id);
					// Secure password hashing if provided
					if (json.get("senha") != null) {
						cliente.setSenha(passwordEncoder.encode(cliente.getSenha()));
					}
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
