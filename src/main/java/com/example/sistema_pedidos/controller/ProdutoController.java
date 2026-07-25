package com.example.sistema_pedidos.controller;

import com.example.sistema_pedidos.model.Produto;
import com.example.sistema_pedidos.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto) {
        return produtoService.salvar(produto);
    }

    @GetMapping
    public List<Produto> listarProduto() {
        return produtoService.listar();
    }

    @GetMapping("/{id}")
    public Produto buscarProdutoPorId(@PathVariable Long id) {
        return produtoService.buscar(id);
    }

    @PutMapping("/{id}")
    public Produto atualizarProdutoPorId(@PathVariable Long id, @RequestBody Produto produtoNovo) {
        return produtoService.atualizar(id, produtoNovo);
    }

    @DeleteMapping("/{id}")
    public String deletarPorId(@PathVariable Long id) {
        produtoService.deletar(id);

        return "Produto deletado com sucesso!";
    }
}
