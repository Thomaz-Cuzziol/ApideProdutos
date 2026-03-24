package org.example.apideprodutos.controller;

import org.example.apideprodutos.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private List<Produto> produtos = new ArrayList<>();

    @PostMapping
    public String cadastrar(@RequestBody Produto produto) {
        produtos.add(produto);
        return "Produto cadastrado com sucesso!";
    }

    @GetMapping
    public List<Produto> listar() {
        return produtos;
    }
}