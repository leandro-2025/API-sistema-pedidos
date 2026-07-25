package com.example.sistema_pedidos.dto;

import com.example.sistema_pedidos.model.Produto;
import com.example.sistema_pedidos.model.StatusPedido;

import java.time.LocalDateTime;
import java.util.List;

public class PedidoResponseDTO {

    private Long id;

    private String cliente;

    private LocalDateTime dataPedido;

    private StatusPedido status;

    private List<ItemPedidoResponseDTO> itens;

    private Double valorTotal;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public List<ItemPedidoResponseDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoResponseDTO> itens) {
        this.itens = itens;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
