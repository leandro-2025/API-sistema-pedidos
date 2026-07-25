package com.example.sistema_pedidos.service;

import com.example.sistema_pedidos.model.Produto;
import com.example.sistema_pedidos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto buscar(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Produto não encontrado!"));
    }

    public Produto atualizar(Long id, Produto produtoNovo) {
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Produto não encontrado!"));

        produtoExistente.setNome(produtoNovo.getNome());
        produtoExistente.setPreco(produtoNovo.getPreco());
        produtoExistente.setDescricao(produtoNovo.getDescricao());
        produtoExistente.setEstoque(produtoNovo.getEstoque());

        return produtoRepository.save(produtoExistente);
    }

    public void deletar(Long id) {
        produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Produto não encontrado!"));

        produtoRepository.deleteById(id);
    }
}
