package com.example.projectcontrol.controller;

import com.example.projectcontrol.dto.*;
import com.example.projectcontrol.model.Setor;
import com.example.projectcontrol.service.SetorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/setores")
@CrossOrigin(origins = "*")
public class SetorController {

    private final SetorService setorService;

    public SetorController(SetorService setorService) {
        this.setorService = setorService;
    }

    @PostMapping
    public Setor adicionar(@RequestBody SetorDTO dto) {
        Setor setor = new Setor();
        setor.setNome(dto.getNome());
        return setorService.adicionar(setor);
    }

    @GetMapping("/{id}")
    public DadosSetorDTO buscarSetorPorId(@PathVariable Integer id) {
        Setor setor = setorService.buscarComFuncionarios(id);
        return DadosSetorDTO.fromEntity(setor);
    }
}
