package com.jogos.jogos_rpg.service;

import com.jogos.jogos_rpg.entity.Personagem;
import com.jogos.jogos_rpg.repository.PersonagemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PersonagemService {

    private final PersonagemRepository repository;

    public PersonagemService(PersonagemRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Personagem salvar(Personagem personagem) {
        if (personagem.getNome() == null || personagem.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do personagem é obrigatório.");
        }
        return this.repository.save(personagem);
    }

    public List<Personagem> listarTodos() {
        return this.repository.findAll();
    }

    public Personagem buscarPorId(Long id) {
        return this.repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Personagem não encontrado com ID: " + id));
    }

    @Transactional
    public Personagem atualizar(Long id, Personagem dados) {
        if (dados.getNome() == null || dados.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do personagem é obrigatório.");
        }
        Personagem existente = this.buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setClasse(dados.getClasse());
        existente.setNivel(dados.getNivel());
        existente.setVida(dados.getVida());
        return this.repository.save(existente);
    }

    @Transactional
    public void excluir(Long id) {
        this.buscarPorId(id);
        this.repository.deleteById(id);
    }
}