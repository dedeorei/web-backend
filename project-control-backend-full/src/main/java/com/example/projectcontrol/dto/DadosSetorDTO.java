package com.example.projectcontrol.dto;

import lombok.*;
import com.example.projectcontrol.model.Funcionario;
import com.example.projectcontrol.model.Setor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosSetorDTO {
    private Integer id;
    private String nome;
    private List<String> funcionarios;

    public static DadosSetorDTO fromEntity(Setor setor) {
        return new DadosSetorDTO(
                setor.getId(),
                setor.getNome(),
                setor.getFuncionarios() != null ? setor.getFuncionarios().stream().map(Funcionario::getNome).toList() : java.util.List.of()
        );
    }
}
