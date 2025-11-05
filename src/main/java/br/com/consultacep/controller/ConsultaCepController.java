package br.com.consultacep.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.consultacep.model.EnderecoModel;
import br.com.consultacep.service.ConsultaCepService;

@RestController
@RequestMapping("/api")
public class ConsultaCepController {
	
	@Autowired
	private ConsultaCepService cepService;
	
	@GetMapping("/consultarcep/{cep}")
	public ResponseEntity<?> ConsultaCepController(@PathVariable String cep) {
		try {
			return ResponseEntity.ok(cepService.ConsultarCep(cep));
		} catch (RuntimeException e) {
	        return ResponseEntity.status(400).body(e.getMessage());
	    } catch (Exception e) {
	        return ResponseEntity.status(500).body("Erro interno: " + e.getMessage());
	    }
	}
}
