package com.example.projectcontrol.repository;

import com.example.projectcontrol.model.Funcionario;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {

    @Query("SELECT f FROM Funcionario f LEFT JOIN FETCH f.projetos WHERE f.id = :id")
    Optional<Funcionario> buscarComProjetos(@Param("id") Integer id);
}
