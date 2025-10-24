/*O ReceitaController que você já fez continua responsável pelas requisições
AJAX / REST (quando o JS for enviar ou buscar dados).*/
package com.TheBar.theBar.controller;

import com.TheBar.theBar.data.ReceitaEntity;
import com.TheBar.theBar.service.ReceitaService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    private final ReceitaService service;

    public ReceitaController(ReceitaService service) {
        this.service = service;
    }

    @PostMapping
    public ReceitaEntity criar(@RequestBody ReceitaEntity receita) {
        return service.criar(receita);
    }

    @GetMapping
    public List<ReceitaEntity> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReceitaEntity> atualizar(@PathVariable Integer id, @RequestBody ReceitaEntity receita) {
        ReceitaEntity atualizada = service.atualizar(id, receita);
        return ResponseEntity.ok(atualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
