package com.example.projectcontrol.controller;

import com.example.projectcontrol.dto.*;
import com.example.projectcontrol.model.Projeto;
import com.example.projectcontrol.service.ProjetoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projetos")
@CrossOrigin(origins = "*")
public class ProjetoController {

    private final ProjetoService projetoService;

    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @PostMapping
    public Projeto adicionar(@RequestBody ProjetoDTO dto) {
        return projetoService.adicionar(dto);
    }

    @GetMapping("/{id}")
    public DadosProjetoDTO buscarProjetoPorId(@PathVariable Integer id) {
        Projeto projeto = projetoService.buscarPorId(id);
        return DadosProjetoDTO.fromEntity(projeto);
    }

    @PostMapping("/{idProjeto}/funcionarios/{idFuncionario}")
    public void vincularFuncionario(@PathVariable Integer idProjeto, @PathVariable Integer idFuncionario) {
        projetoService.vincularFuncionario(idProjeto, idFuncionario);
    }

    @GetMapping
    public List<DadosProjetoDTO> listarTodos() {
        return projetoService.listarTodos().stream().map(DadosProjetoDTO::fromEntity).toList();
    }
}
