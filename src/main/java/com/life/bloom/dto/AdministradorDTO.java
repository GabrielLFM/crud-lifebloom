package com.life.bloom.dto;


import com.life.bloom.entities.Administrador;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AdministradorDTO {
	
	private long id;
	@NotBlank(message = "Digite um nome valido")
	private String name;
	@NotBlank(message = "Digite um email valido") @Email
	private String email;
	@Size(min = 6, max = 20, message = "A senha deve ter entre 2 a 20 caracteres")
	private String password;

	
	public AdministradorDTO(Administrador admin) {
		this.name = admin.getName();
		this.email = admin.getEmail();
	}
	
	
	public AdministradorDTO() {
		super();
	}


	public AdministradorDTO(long id, String name, String email, String password) {
		this.name = name;
		this.email = email;
		this.password = password;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
