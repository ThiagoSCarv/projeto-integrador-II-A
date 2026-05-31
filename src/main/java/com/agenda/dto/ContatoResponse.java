package com.agenda.dto;

import com.agenda.model.Contato;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ContatoResponse {

    private Long id;
    private String nome;
    private String telefone;
    private String email;

    public static ContatoResponse fromEntity(Contato contato) {
        return new ContatoResponse(contato.getId(), contato.getNome(), contato.getTelefone(), contato.getEmail());
    }
}
