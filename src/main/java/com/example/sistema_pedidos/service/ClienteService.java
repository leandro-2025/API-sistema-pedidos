package com.example.sistema_pedidos.service;

import com.example.sistema_pedidos.model.Cliente;
import com.example.sistema_pedidos.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscar(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));
    }

    public Cliente atualizar(Long id, Cliente clienteNovo) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));

        clienteExistente.setNome(clienteNovo.getNome());
        clienteExistente.setEmail(clienteNovo.getEmail());
        clienteExistente.setTelefone(clienteNovo.getTelefone());
        clienteExistente.setPedidos(clienteNovo.getPedidos());

        return clienteRepository.save(clienteExistente);
    }

    public void deletar(Long id) {
        clienteRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));

        clienteRepository.deleteById(id);
    }
}
