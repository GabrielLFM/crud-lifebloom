package com.life.bloom.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.life.bloom.dto.ClienteDTO;
import com.life.bloom.entities.Cliente;
import com.life.bloom.repository.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienteRepository;
	
	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	public ClienteDTO criarCliente(ClienteDTO dto) {
		Cliente cliente = new Cliente(dto);
		clienteRepository.save(cliente);
		ClienteDTO cdto = new ClienteDTO(cliente);
		return cdto;
	}
	
	public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(long id) {
        return clienteRepository.findById(id).get();
    }

    public void atualizarCliente(long id, ClienteDTO dto) {
        Cliente cliente = buscarPorId(id);
        cliente.setName(dto.getName());
        cliente.setPassword(dto.getPassword());
        cliente.setHeight(dto.getHeight());
        cliente.setWeight(dto.getWeight());
        clienteRepository.save(cliente);
    }

    public void deletarCliente(long id) {
        clienteRepository.deleteById(id);
    }

}
