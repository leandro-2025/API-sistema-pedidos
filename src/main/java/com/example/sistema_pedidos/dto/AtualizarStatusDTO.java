package com.example.sistema_pedidos.dto;

import com.example.sistema_pedidos.model.StatusPedido;

public class AtualizarStatusDTO {

    private StatusPedido status;

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }
}
