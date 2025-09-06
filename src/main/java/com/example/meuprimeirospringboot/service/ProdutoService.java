package com.example.meuprimeirospringboot.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.meuprimeirospringboot.excepcions.RecursoNaoEncontrado;
import com.example.meuprimeirospringboot.model.Produto;
import com.example.meuprimeirospringboot.repository.ProdutoRepository;

@Service

public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto obterProdutoPorId(Long id) {
        return produtoRepository.findById(id)
         .orElseThrow(() -> new RecursoNaoEncontrado("Produto com ID " + id + " não encontrado."));
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id) {
        produtoRepository.deleteById(id);
    }
    
}
