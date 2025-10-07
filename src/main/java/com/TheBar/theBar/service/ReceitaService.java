package com.TheBar.theBar.service;

import com.TheBar.theBar.data.ReceitaEntity;
import com.TheBar.theBar.data.ReceitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceitaService {

    private final ReceitaRepository repository;

    public ReceitaService(ReceitaRepository repository) {
        this.repository = repository;
    }

    public ReceitaEntity criar(ReceitaEntity receita) {
        if (receita.getNome() == null || receita.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório");
        }
        return repository.save(receita);
    }

    public List<ReceitaEntity> listar() {
        return repository.findAll();
    }

    public ReceitaEntity atualizar(Integer id, ReceitaEntity nova) {
        ReceitaEntity existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Receita não encontrada"));
        existente.setNome(nova.getNome());
        existente.setIngredientes(nova.getIngredientes());
        existente.setInstrucoes(nova.getInstrucoes());
        return repository.save(existente);
    }

    public void deletar(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Receita não encontrada");
        }
        repository.deleteById(id);
    }
}
