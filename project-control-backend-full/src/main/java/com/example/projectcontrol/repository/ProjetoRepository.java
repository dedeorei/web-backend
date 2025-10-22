package com.example.projectcontrol.repository;

import com.example.projectcontrol.model.Projeto;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProjetoRepository extends JpaRepository<Projeto, Integer> {

    @Query("SELECT p FROM Projeto p LEFT JOIN FETCH p.funcionarios WHERE p.id = :id")
    Optional<Projeto> buscarProjetoComFuncionarios(@Param("id") Integer id);

    @Query("SELECT p FROM Projeto p WHERE p.dataInicio BETWEEN :inicio AND :fim")
    List<Projeto> buscarPorPeriodo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);
}
