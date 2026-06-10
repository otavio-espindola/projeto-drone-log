package org.example.dronelog.repository;

import org.example.dronelog.model.Drone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DroneRepository extends JpaRepository<Drone, Long> {

    // TODO: garantir que as consultas estão de acordo.
    List<Drone> findByDisponivel(Boolean disponivel);
}
