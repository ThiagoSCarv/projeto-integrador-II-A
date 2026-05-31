package com.agenda.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.agenda.model.Contato;
import com.agenda.repository.ContatoRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Popula a base com contatos de exemplo na primeira execução.
 * Só insere quando a tabela está vazia, evitando duplicação a cada reinício.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ContatoRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            log.info("Seed ignorado: já existem {} contatos cadastrados.", repository.count());
            return;
        }

        List<Contato> contatos = List.of(
                novo("Ana Souza", "(11) 98765-4321", "ana.souza@example.com"),
                novo("Bruno Carvalho", "(11) 99812-3344", "bruno.carvalho@example.com"),
                novo("Carla Mendes", "(21) 99654-2211", "carla.mendes@example.com"),
                novo("Daniel Oliveira", "(31) 98477-9988", "daniel.oliveira@example.com"),
                novo("Eduarda Lima", "(41) 99321-7766", "eduarda.lima@example.com"),
                novo("Felipe Rocha", "(51) 98233-1100", "felipe.rocha@example.com"),
                novo("Gabriela Nunes", "(61) 99145-8822", "gabriela.nunes@example.com"),
                novo("Henrique Alves", "(71) 98099-4455", "henrique.alves@example.com"),
                novo("Isabela Castro", "(81) 99077-6633", "isabela.castro@example.com"),
                novo("João Pereira", "(85) 98966-2299", "joao.pereira@example.com"),
                novo("Karina Ribeiro", "(11) 98855-7744", "karina.ribeiro@example.com"),
                novo("Lucas Fernandes", "(19) 99744-3388", "lucas.fernandes@example.com"),
                novo("Marina Gomes", "(27) 98633-9911", "marina.gomes@example.com"),
                novo("Nelson Barbosa", "(48) 99522-1166", "nelson.barbosa@example.com"),
                novo("Olívia Martins", "(62) 98411-5500", "olivia.martins@example.com"),
                novo("Pedro Henrique", "(67) 99300-4477", "pedro.henrique@example.com"),
                novo("Renata Dias", "(91) 98299-8833", "renata.dias@example.com"),
                novo("Samuel Teixeira", "(98) 99188-2244", "samuel.teixeira@example.com"),
                novo("Tatiane Moraes", "(11) 98177-6655", "tatiane.moraes@example.com"),
                novo("Vinícius Araújo", "(21) 99066-1199", "vinicius.araujo@example.com"));

        repository.saveAll(contatos);
        log.info("Seed inicial: {} contatos inseridos.", contatos.size());
    }

    private Contato novo(String nome, String telefone, String email) {
        Contato contato = new Contato(nome, telefone);
        contato.setEmail(email);
        return contato;
    }
}
