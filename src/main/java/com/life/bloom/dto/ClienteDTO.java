package com.life.bloom.dto;

import com.life.bloom.entities.Cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClienteDTO {
	
	private long id;
	@NotBlank(message = "Digite um nome valido")
	private String name;
	@NotBlank(message = "Digite um email valido") @Email
	private String email;
	@Size(min = 6, max = 20, message = "A senha deve ter entre 6 a 20 caracteres")
	private String password;
	@NotBlank
	private double height;
	@NotBlank
	private double weight;

	
	public ClienteDTO(Cliente client) {
		this.name = client.getName();
		this.email = client.getEmail();
		this.height = client.getHeight();
		this.weight = client.getWeight();
	}
	
	
	public ClienteDTO(long id, String name, String email, String password, double height, double weight) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.height = height;
		this.weight = weight;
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


	public double getHeight() {
		return height;
	}


	public void setHeight(double height) {
		this.height = height;
	}


	public double getWeight() {
		return weight;
	}


	public void setWeight(double weight) {
		this.weight = weight;
	}
	
	

}
