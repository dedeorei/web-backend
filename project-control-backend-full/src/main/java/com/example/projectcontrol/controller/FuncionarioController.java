package com.example.projectcontrol.controller;

import com.example.projectcontrol.dto.FuncionarioDTO;
import com.example.projectcontrol.model.Funcionario;
import com.example.projectcontrol.service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/funcionarios")
@CrossOrigin(origins = "*")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @PostMapping
    public Funcionario adicionar(@RequestBody FuncionarioDTO dto) {
        return funcionarioService.adicionar(dto);
    }

    @GetMapping("/{id}/projetos")
    public Funcionario buscarProjetos(@PathVariable Integer id) {
        return funcionarioService.buscarComProjetos(id);
    }
}
