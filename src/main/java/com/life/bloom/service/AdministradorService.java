package com.life.bloom.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.life.bloom.dto.AdministradorDTO;
import com.life.bloom.entities.Administrador;
import com.life.bloom.repository.AdministradorRepository;

@Service
public class AdministradorService {
		
		private final AdministradorRepository administradorRepository;
		
		public AdministradorService(AdministradorRepository administradorRepository) {
			this.administradorRepository = administradorRepository;
		}
		
		public AdministradorDTO criarAdministrador(AdministradorDTO dto) {
			Administrador admin = new Administrador(dto);
			administradorRepository.save(admin);
			AdministradorDTO adto = new AdministradorDTO(admin);
			return adto;
		}
		
		public List<Administrador> listarAdministradores() {
	        return administradorRepository.findAll();
	    }

	    public Administrador buscarPorId(long id) {
	        return administradorRepository.findById(id).get();
	    }

	    public void atualizarAdministrador(long id, AdministradorDTO dto) {
	        Administrador admin = buscarPorId(id);
	        admin.setName(dto.getName());
	        admin.setPassword(dto.getPassword());
	        administradorRepository.save(admin);
	    }

	    public void deletarAdministrador(long id) {
	        administradorRepository.deleteById(id);
	    }
	    
	}
