package com.example.meuprimeirospringboot.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;  

import com.example.meuprimeirospringboot.excepcions.RecursoNaoEncontrado;
import com.example.meuprimeirospringboot.model.Produto;
import com.example.meuprimeirospringboot.repository.ProdutoRepository;
import com.example.meuprimeirospringboot.service.ProdutoService;






@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService, ProdutoRepository produtoRepository) {
        this.produtoService = produtoService;
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public List<Produto> listarProduto() {
        return produtoService.listarProdutos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarProduto(@PathVariable Long id) {
       try {
              Produto produto = produtoService.obterProdutoPorId(id);
              return ResponseEntity.ok(produto);
          
       } catch (RecursoNaoEncontrado e) {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
       }
    }

    @PostMapping
    public Produto criaProduto(@RequestBody Produto produto) {
    return produtoService.salvarProduto(produto);
    }

    @DeleteMapping("/{id}")
public void deletarProduto(@PathVariable Long id) {
    if (!produtoRepository.existsById(id)) {
        throw new RecursoNaoEncontrado("Produto com ID " + id + " não encontrado.");
    }
    produtoRepository.deleteById(id);
}
    
    
}
