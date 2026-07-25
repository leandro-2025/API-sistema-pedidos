package com.example.sistema_pedidos.controller;

import com.example.sistema_pedidos.dto.AtualizarStatusDTO;
import com.example.sistema_pedidos.dto.PedidoDTO;
import com.example.sistema_pedidos.dto.PedidoResponseDTO;
import com.example.sistema_pedidos.model.StatusPedido;
import com.example.sistema_pedidos.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public PedidoResponseDTO criarPedido(@RequestBody PedidoDTO dto) {
        return pedidoService.criar(dto);
    }

    @GetMapping
    public List<PedidoResponseDTO> listarPedidos() {
        return pedidoService.listar();
    }

    @GetMapping("/{id}")
    public PedidoResponseDTO buscarPedidoPorId(@PathVariable Long id) {
        return pedidoService.buscar(id);
    }

    @PatchMapping("/{id}/status")
    public PedidoResponseDTO atualizarStatusDoPedido(@PathVariable Long id, @RequestBody AtualizarStatusDTO dto) {
        return pedidoService.atualizarStatus(id, dto);
    }

    @PatchMapping("/{id}/cancelar")
    public PedidoResponseDTO cancelarPedido(@PathVariable Long id) {
        return pedidoService.cancelarPedido(id);
    }
}
