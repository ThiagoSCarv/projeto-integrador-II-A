package com.agenda.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.agenda.dto.ContatoRequest;
import com.agenda.dto.ContatoResponse;
import com.agenda.service.ContatoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/contatos")
@RequiredArgsConstructor
public class ContatoController {

    private final ContatoService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContatoResponse cadastrar(@Valid @RequestBody ContatoRequest request) {
        return service.criar(request);
    }

    @GetMapping
    public List<ContatoResponse> listarOuBuscar(@RequestParam(required = false) String nome) {
        if (nome != null) {
            return service.buscarPorNome(nome);
        }
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    public ContatoResponse atualizar(@PathVariable Long id, @Valid @RequestBody ContatoRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerPorNome(@RequestParam String nome) {
        service.removerPorNome(nome);
    }
}
