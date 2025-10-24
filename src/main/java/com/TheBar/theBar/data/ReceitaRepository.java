package com.TheBar.theBar.data;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceitaRepository extends JpaRepository<ReceitaEntity, Integer> {
    // Pode adicionar buscas personalizadas se quiser, exemplo:
    // List<ReceitaEntity> findByNomeContainingIgnoreCase(String nome);
  List<ReceitaEntity> findByNomeContainingIgnoreCase(String nome);

}