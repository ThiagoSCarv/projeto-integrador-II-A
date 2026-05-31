package com.agenda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agenda.model.Contato;

public interface ContatoRepository extends JpaRepository<Contato, Long> {

    List<Contato> findByNomeContainingIgnoreCase(String nome);

    List<Contato> findByNomeIgnoreCase(String nome);
}
