package com.TheBar.theBar.mvnController;

import com.TheBar.theBar.data.ReceitaEntity;
import com.TheBar.theBar.dto.ReceitaDTO;
import com.TheBar.theBar.service.ReceitaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;
// import java.util.stream.Collectors;

@Controller
@RequestMapping("/")
public class ReceitaMvnController {

    private final ReceitaService service;

    @Autowired
    public ReceitaMvnController(ReceitaService service) {
        this.service = service;
    }
    @GetMapping
    public String index(@RequestParam(value = "nome", required = false) String nome, Model model) {
        if (nome != null && !nome.isBlank()) {
            model.addAttribute("receitas", service.buscarPorNome(nome));
        } else {
            model.addAttribute("receitas", service.listar());
        }

        model.addAttribute("nome", nome); // mantém o texto no campo de busca
        return "index";
    }

    /*@GetMapping
    public String index(Model model) {
        model.addAttribute("receitas", service.listar());
        return "index";
    }*/

    @GetMapping("/receita-nova")
    public String novaReceitaForm(Model model) {
        model.addAttribute("receitaDTO", new ReceitaDTO());
        return "receita-nova";
    }
    @PostMapping("/salvar-receita")
    @ResponseBody
    public ResponseEntity<?> salvarReceita(@ModelAttribute @Valid ReceitaDTO receitaDTO, BindingResult br) {
        if (br.hasErrors()) {
            return ResponseEntity.badRequest().body("Dados inválidos");
        }
        service.criar(dtoParaEntity(receitaDTO));
        return ResponseEntity.ok("Receita criada com sucesso!");
    }
        /*@PostMapping("/salvar-receita")
    public String salvarReceita(@ModelAttribute @Valid ReceitaDTO receitaDTO, BindingResult br, RedirectAttributes rd) {
        if (br.hasErrors()) return "receita-nova";
        service.criar(dtoParaEntity(receitaDTO));
        rd.addFlashAttribute("mensagem", "Receita criada");
        return "redirect:/";
    }*/


    @GetMapping("/receita/{id}")
    public String detalhes(@PathVariable Integer id, Model model) {
        ReceitaEntity receita = service.buscarPorId(id);
        model.addAttribute("receita", receita);
        return "receita-detalhes";
    }

    @GetMapping("/receita/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model) {
        ReceitaEntity receita = service.buscarPorId(id);
        ReceitaDTO dto = entityParaDTO(receita);
        model.addAttribute("receitaDTO", dto);
        return "receita-editar";
    }
    
    @DeleteMapping("/receita/{id}/excluir")
    @ResponseBody
    public ResponseEntity<?> excluir(@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.ok("Receita excluída com sucesso!");
    }

    /*@GetMapping("/receita/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model) {
        ReceitaEntity e = service.buscarPorId(id);
        model.addAttribute("receitaDTO", entityParaDTO(e));
        return "receita-editar";
    }*/

    @PostMapping("/salvar-edicao-receita")
    public String edicaoReceita(@ModelAttribute @Valid ReceitaDTO receitaDTO, BindingResult br, RedirectAttributes redirect) {
        if (br.hasErrors()) {
            return "receita-editar";
        }
        ReceitaEntity nova = dtoParaEntity(receitaDTO);
        service.atualizar(receitaDTO.getId(), nova);
        redirect.addFlashAttribute("mensagem", "Receita editada com sucesso!");
        return "redirect:/receita/" + receitaDTO.getId();
    }
    /*@PostMapping("/salvar-edicao-receita")
    public String edicaoReceita(@ModelAttribute @Valid ReceitaDTO receitaDTO, BindingResult br, RedirectAttributes rd) {
        if (br.hasErrors()) return "receita-editar";
        service.atualizar(receitaDTO.getId(), dtoParaEntity(receitaDTO));
        rd.addFlashAttribute("mensagem", "Editada com sucesso");
        return "redirect:/receita/" + receitaDTO.getId();
    }*/

    // conversores DTO --> Entity
    private ReceitaEntity dtoParaEntity(ReceitaDTO dto) {
        ReceitaEntity e = new ReceitaEntity();
        e.setId(dto.getId());
        e.setNome(dto.getNome());
        e.setDescricao(dto.getDescricao());
        e.setIngredientes(dto.getIngredientes());
        e.setInstrucoes(dto.getInstrucoes());
        return e;
    }

    private ReceitaDTO entityParaDTO(ReceitaEntity e) {
        return new ReceitaDTO(e.getId(), e.getNome(), e.getDescricao(), e.getIngredientes(), e.getInstrucoes());
    }

}
