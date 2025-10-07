package com.TheBar.theBar.data;

import com.TheBar.theBar.data.ReceitaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceitaRepository extends JpaRepository<ReceitaEntity, Integer> {
    // Pode adicionar buscas personalizadas se quiser, exemplo:
    // List<ReceitaEntity> findByNomeContainingIgnoreCase(String nome);
}
/* ReceitaEntity salvar(ReceitaEntity receita);
    List<ReceitaEntity> findAll();
    ReceitaEntity findById(Integer id);
    public void deletar(Integer id);*/