package com.example.projectcontrol.repository;

import com.example.projectcontrol.model.Setor;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SetorRepository extends JpaRepository<Setor, Integer> {

    @Query("SELECT s FROM Setor s LEFT JOIN FETCH s.funcionarios WHERE s.id = :id")
    Optional<Setor> buscarComFuncionarios(@Param("id") Integer id);
}
