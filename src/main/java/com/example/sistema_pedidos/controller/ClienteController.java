package com.example.sistema_pedidos.controller;

import com.example.sistema_pedidos.model.Cliente;
import com.example.sistema_pedidos.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente criarCliente(@RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable Long id) {
        return clienteService.buscar(id);
    }

    @PutMapping("/{id}")
    public Cliente atualizarClientePorId(@PathVariable Long id, @RequestBody Cliente clienteNvo) {
        return clienteService.atualizar(id, clienteNvo);
    }

    @DeleteMapping("/{id}")
    public String deletarClientePorId(@PathVariable Long id) {
        clienteService.deletar(id);

        return "Cliente deletado com sucesso!";
    }
}
