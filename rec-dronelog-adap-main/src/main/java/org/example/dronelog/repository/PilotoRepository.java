package org.example.dronelog.repository;

import org.example.dronelog.model.Piloto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PilotoRepository extends JpaRepository<Piloto, Long> {

    List<Piloto> findByNome(String nome);
    //TODO: Achar piloto pelo nome.
}
