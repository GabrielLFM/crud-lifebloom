package com.life.bloom.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.life.bloom.dto.AdministradorDTO;
import com.life.bloom.service.AdministradorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
public class AdministradorController {
	
	private final AdministradorService administradorService;
	
	public AdministradorController(AdministradorService administradorService) {
		this.administradorService = administradorService;
	}

	@PostMapping("/criar")
	public ResponseEntity<?> criarAdministrador(@Valid @RequestBody AdministradorDTO dto){
		administradorService.criarAdministrador(dto);
		return ResponseEntity.ok("Usuario cadastrado com sucesso!");
	}	
	
    @GetMapping("/listar")
    public ResponseEntity<?> listarAdmnistradores() {
        return ResponseEntity.ok(administradorService.listarAdministradores());
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable long id) {
        return ResponseEntity.ok(administradorService.buscarPorId(id));
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> atualizarAdministrador(@PathVariable long id, @Valid @RequestBody AdministradorDTO dto) {
        administradorService.atualizarAdministrador(id, dto);
        return ResponseEntity.ok("Administrador atualizado com sucesso!");
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<?> deletarAdministrador(@PathVariable long id) {
        administradorService.deletarAdministrador(id);
        return ResponseEntity.ok("Administrador deletado com sucesso!");
    }

}
