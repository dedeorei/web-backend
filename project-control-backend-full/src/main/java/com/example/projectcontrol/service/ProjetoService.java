package com.example.projectcontrol.service;

import com.example.projectcontrol.dto.ProjetoDTO;
import com.example.projectcontrol.model.Funcionario;
import com.example.projectcontrol.model.Projeto;
import com.example.projectcontrol.repository.FuncionarioRepository;
import com.example.projectcontrol.repository.ProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final FuncionarioRepository funcionarioRepository;

    public ProjetoService(ProjetoRepository projetoRepository, FuncionarioRepository funcionarioRepository) {
        this.projetoRepository = projetoRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    public Projeto adicionar(ProjetoDTO dto) {
        Projeto projeto = new Projeto();
        projeto.setDescricao(dto.getDescricao());
        projeto.setDataInicio(dto.getDataInicio());
        projeto.setDataFim(dto.getDataFim());
        return projetoRepository.save(projeto);
    }

    public Projeto buscarPorId(Integer id) {
        return projetoRepository.buscarProjetoComFuncionarios(id)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));
    }

    public void vincularFuncionario(Integer idProjeto, Integer idFuncionario) {
        Projeto projeto = buscarPorId(idProjeto);
        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        projeto.getFuncionarios().add(funcionario);
        projetoRepository.save(projeto);
    }

    public List<Projeto> buscarPorPeriodo(java.time.LocalDate inicio, java.time.LocalDate fim) {
        return projetoRepository.buscarPorPeriodo(inicio, fim);
    }

    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }
}
