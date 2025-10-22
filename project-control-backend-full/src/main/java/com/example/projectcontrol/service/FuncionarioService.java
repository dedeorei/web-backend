package com.example.projectcontrol.service;

import com.example.projectcontrol.dto.FuncionarioDTO;
import com.example.projectcontrol.model.Funcionario;
import com.example.projectcontrol.model.Setor;
import com.example.projectcontrol.repository.FuncionarioRepository;
import com.example.projectcontrol.repository.SetorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final SetorRepository setorRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository, SetorRepository setorRepository) {
        this.funcionarioRepository = funcionarioRepository;
        this.setorRepository = setorRepository;
    }

    public Funcionario adicionar(FuncionarioDTO dto) {
        Setor setor = setorRepository.findById(dto.getSetorId())
                .orElseThrow(() -> new RuntimeException("Setor não encontrado"));
        Funcionario funcionario = new Funcionario();
        funcionario.setNome(dto.getNome());
        funcionario.setSetor(setor);
        return funcionarioRepository.save(funcionario);
    }

    public Funcionario buscarComProjetos(Integer id) {
        return funcionarioRepository.buscarComProjetos(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.findAll();
    }
}
