package com.example.meuprimeirospringboot.excepcions;


public class RecursoNaoEncontrado extends RuntimeException {
    public RecursoNaoEncontrado(String mensagem) {
        super(mensagem);
    }
}