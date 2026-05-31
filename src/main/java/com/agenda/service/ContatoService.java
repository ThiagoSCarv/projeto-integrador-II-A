package com.agenda.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agenda.dto.ContatoRequest;
import com.agenda.dto.ContatoResponse;
import com.agenda.exception.ContatoNaoEncontradoException;
import com.agenda.model.Contato;
import com.agenda.repository.ContatoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContatoService {

    private final ContatoRepository repository;

    @Transactional
    public ContatoResponse criar(ContatoRequest request) {
        Contato contato = new Contato(request.getNome(), request.getTelefone());
        contato.setEmail(request.getEmail());
        Contato salvo = repository.save(contato);
        return ContatoResponse.fromEntity(salvo);
    }

    @Transactional(readOnly = true)
    public List<ContatoResponse> listarTodos() {
        return repository.findAll().stream()
                .map(ContatoResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ContatoResponse> buscarPorNome(String termo) {
        String filtro = termo == null ? "" : termo.trim();
        return repository.findByNomeContainingIgnoreCase(filtro).stream()
                .map(ContatoResponse::fromEntity)
                .toList();
    }

    @Transactional
    public ContatoResponse atualizar(Long id, ContatoRequest request) {
        Contato contato = repository.findById(id)
                .orElseThrow(() -> new ContatoNaoEncontradoException(id));
        contato.setNome(request.getNome());
        contato.setTelefone(request.getTelefone());
        contato.setEmail(request.getEmail());
        return ContatoResponse.fromEntity(repository.save(contato));
    }

    @Transactional
    public void removerPorNome(String nome) {
        String filtro = nome == null ? "" : nome.trim();
        List<Contato> contatos = repository.findByNomeIgnoreCase(filtro);
        if (contatos.isEmpty()) {
            throw new ContatoNaoEncontradoException(filtro);
        }
        repository.deleteAll(contatos);
    }
}
