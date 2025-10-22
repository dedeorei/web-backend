package com.example.projectcontrol.dto;

import lombok.*;
import com.example.projectcontrol.model.Funcionario;
import com.example.projectcontrol.model.Projeto;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosProjetoDTO {
    private Integer id;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private List<String> funcionarios;

    public static DadosProjetoDTO fromEntity(Projeto projeto) {
        return new DadosProjetoDTO(
                projeto.getId(),
                projeto.getDescricao(),
                projeto.getDataInicio(),
                projeto.getDataFim(),
                projeto.getFuncionarios() != null ? projeto.getFuncionarios().stream().map(Funcionario::getNome).toList() : java.util.List.of()
        );
    }
}
