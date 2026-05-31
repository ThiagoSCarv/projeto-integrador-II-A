package com.agenda.exception;

public class ContatoNaoEncontradoException extends RuntimeException {

    public ContatoNaoEncontradoException(Long id) {
        super("Contato não encontrado para o id " + id + ".");
    }

    public ContatoNaoEncontradoException(String nome) {
        super("Contato não encontrado para o nome '" + nome + "'.");
    }
}
