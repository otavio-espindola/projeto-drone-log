package org.example.dronelog.repository;

import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.StatusMissao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MissaoVooRepository extends JpaRepository<MissaoVoo, Long> {

    // Consultas simples para os filtros principais.
    //TODO: Achar missão através do status.
    //TODO: Achar missão através da data prevista.

    List<MissaoVoo> findByLocalOperacaoContainingIgnoreCase(String localOperacao);
    List<MissaoVoo> findByStatus(StatusMissao status);
    List<MissaoVoo> findByDataPrevista(LocalDate dataPrevista);
}
