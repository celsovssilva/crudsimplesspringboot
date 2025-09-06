package com.example.meuprimeirospringboot.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.meuprimeirospringboot.model.Produto;


public interface  ProdutoRepository extends JpaRepository<Produto, Long> {
    
    

}
