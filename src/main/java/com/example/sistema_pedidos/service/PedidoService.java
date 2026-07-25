package com.example.sistema_pedidos.service;

import com.example.sistema_pedidos.dto.*;
import com.example.sistema_pedidos.model.*;
import com.example.sistema_pedidos.repository.ClienteRepository;
import com.example.sistema_pedidos.repository.ItemPedidoRepository;
import com.example.sistema_pedidos.repository.PedidoRepository;
import com.example.sistema_pedidos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import com.example.sistema_pedidos.model.StatusPedido;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final ItemPedidoRepository itemPedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository, ItemPedidoRepository itemPedidoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.itemPedidoRepository = itemPedidoRepository;
    }

    public PedidoResponseDTO criar(PedidoDTO dto) {

        if (dto.getClienteId() == null) {
            throw new RuntimeException("O cliente não pode ficar nulo!");
        }

        if (dto.getItens() == null || dto.getItens().isEmpty()){
            throw new RuntimeException("Os pedido deve possuir pelo menos um item!");
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));

        Pedido pedido = new Pedido();
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setCliente(cliente);
        pedido.setDataPedido(LocalDateTime.now());

        pedidoRepository.save(pedido);

        Double valorTotal = 0.0;


        for (ItemPedidoDTO itemDTO : dto.getItens()) {

            if (itemDTO.getProdutoId() == null) {
                throw new RuntimeException("O produto do item é obrigátorio!");
            }
            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(()-> new RuntimeException("Produto não encontrado!"));

            if (itemDTO.getQuantidade() <= 0){
                throw new RuntimeException("A quantidade deste produto deve ser maior que zero!");
            }

            if (itemDTO.getQuantidade() > produto.getEstoque()) {
                throw new RuntimeException("Estoque insuficiente!");
            }

            Double subTotal = produto.getPreco() * itemDTO.getQuantidade();

            produto.setEstoque(produto.getEstoque() - itemDTO.getQuantidade());

            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setQuantidade(itemDTO.getQuantidade());
            itemPedido.setProduto(produto);
            itemPedido.setPedido(pedido);
            pedido.getItens().add(itemPedido);
            itemPedido.setSubTotal(subTotal);

            produtoRepository.save(produto);

            itemPedidoRepository.save(itemPedido);

            valorTotal += subTotal;

        }

        pedido.setValorTotal(valorTotal);

        pedidoRepository.save(pedido);

        return converterParaResponse(pedido);
    }

    public List<PedidoResponseDTO> listar() {

        List<Pedido> pedidos = pedidoRepository.findAll();

        List<PedidoResponseDTO> resposta = new ArrayList<>();

        for(Pedido pedido : pedidos) {
            resposta.add(converterParaResponse(pedido));
        }

        return resposta;
    }

    public PedidoResponseDTO buscar(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Pedido não encontrado!"));

        return converterParaResponse(pedido);
    }

    public PedidoResponseDTO atualizarStatus(Long id, AtualizarStatusDTO dto) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Pedido não encontrado!"));

        switch (pedido.getStatus()) {

            case PENDENTE:
                if ((dto.getStatus() != StatusPedido.PAGO) && (dto.getStatus() != StatusPedido.CANCELADO)){
                    throw new RuntimeException("Este pedido só pode ser atualizado para PAGO ou CANCELADO!");
                }
                break;

            case PAGO:
                if ((dto.getStatus() != StatusPedido.ENVIADO) && (dto.getStatus() != StatusPedido.CANCELADO)) {
                    throw new RuntimeException("Este pedido só pode ser atualizado para ENVIADO ou CANCELADO!");
                }

                break;

            case ENVIADO:
                if (dto.getStatus() != StatusPedido.ENTREGUE) {
                    throw new RuntimeException("Este pedido só pode ser atualizado para ENTREGUE!");
                }
                break;

            case ENTREGUE:
                throw new RuntimeException("Pedidos entregues não podem mais ser alterados!");

            case CANCELADO:
                throw new RuntimeException("Pedidos cancelados não podem mais ser alterados!");
        }

        pedido.setStatus(dto.getStatus());

        pedido = pedidoRepository.save(pedido);

        return converterParaResponse(pedido);


    }

    public PedidoResponseDTO cancelarPedido(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Pedido não encontrado!"));

        if (pedido.getStatus() != StatusPedido.PENDENTE && pedido.getStatus() != StatusPedido.PAGO) {
            throw new RuntimeException("Este pedido não pode ser cancelado!");
        }

        for (ItemPedido item : pedido.getItens()){

            Produto produto = item.getProduto();
            produto.setEstoque(item.getQuantidade() + produto.getEstoque());

            produtoRepository.save(produto);
        }

        pedido.setStatus(StatusPedido.CANCELADO);

        pedidoRepository.save(pedido);

        return converterParaResponse(pedido);
    }

    private PedidoResponseDTO converterParaResponse(Pedido pedido) {

        PedidoResponseDTO dto = new PedidoResponseDTO();

        dto.setId(pedido.getId());
        dto.setCliente(pedido.getCliente().getNome());
        dto.setStatus(pedido.getStatus());
        dto.setValorTotal(pedido.getValorTotal());
        dto.setDataPedido(pedido.getDataPedido());

        List<ItemPedidoResponseDTO> resposta = new ArrayList<>();

        for (ItemPedido item : pedido.getItens()) {

            ItemPedidoResponseDTO itemDTO = new ItemPedidoResponseDTO();

            itemDTO.setProduto(item.getProduto().getNome());
            itemDTO.setQuantidade(item.getQuantidade());
            itemDTO.setSubTotal(item.getSubTotal());

            resposta.add(itemDTO);

        }

        dto.setItens(resposta);

        return dto;
    }
}
