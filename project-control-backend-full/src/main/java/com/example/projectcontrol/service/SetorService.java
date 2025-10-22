package com.example.projectcontrol.service;

import com.example.projectcontrol.model.Setor;
import com.example.projectcontrol.repository.SetorRepository;
import org.springframework.stereotype.Service;

@Service
public class SetorService {

    private final SetorRepository setorRepository;

    public SetorService(SetorRepository setorRepository) {
        this.setorRepository = setorRepository;
    }

    public Setor adicionar(Setor setor) {
        return setorRepository.save(setor);
    }

    public Setor buscarComFuncionarios(Integer id) {
        return setorRepository.buscarComFuncionarios(id)
                .orElseThrow(() -> new RuntimeException("Setor não encontrado"));
    }
}
