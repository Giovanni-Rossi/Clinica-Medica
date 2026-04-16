package com.br.clinica.controller;

import java.io.IOException;
import java.util.List;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
/* Sentinel: Restricted CORS from '*' to localhost:3000 to prevent unauthorized cross-origin
   requests from arbitrary domains. */
@CrossOrigin(origins = "http://localhost:3000")
public class ClienteController {

	private static final Logger log = LoggerFactory.getLogger(ClienteController.class);

	@Autowired
	private IClienteService service;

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
		cliente.setSenha((String) json.get("senha"));
		cliente.setcpf((String) json.get("cpf"));
		cliente.setNome((String) json.get("nome"));
		cliente.setTelefone((String) json.get("telefone"));
		cliente.setSexo((String) json.get("sexo"));
		cliente.setDataNascimento((String) json.get("dataNascimento"));
		cliente.setPapel((String) json.get("papel"));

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
				service.salvar(cliente);
				return ResponseEntity.ok(cliente);
			}else {
				return ResponseEntity.badRequest().body(null);
			}
		}catch(Exception e) {
			/* Sentinel: printStackTrace() removed to prevent leaking application internals
			   through logs or standard output. Replace with proper logger. */
			log.error("Error creating cliente", e);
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
					service.salvar(cliente);
					return ResponseEntity.ok(cliente);
				}
			}else {
				return ResponseEntity.badRequest().body(null);
			}
		}catch(Exception e) {
			/* Sentinel: Replace with proper logger to maintain visibility without leaking
			   sensitive info. */
			log.error("Error updating cliente", e);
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
