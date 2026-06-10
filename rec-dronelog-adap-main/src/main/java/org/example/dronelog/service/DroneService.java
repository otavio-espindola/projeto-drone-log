package org.example.dronelog.service;

import org.example.dronelog.dto.*;
import org.example.dronelog.dto.DroneResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Drone;
import org.example.dronelog.repository.DroneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DroneService {

    private final DroneRepository droneRepository;

    public DroneService(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    public List<DroneResponseDTO> listar(Boolean disponivel) {
        List<Drone> drones;

        if (disponivel == null) {
            drones = droneRepository.findAll();
        } else {
            drones = droneRepository.findByDisponivel(disponivel);
        }

        return drones.stream().map(this::toResponse).toList();
    }

    //TODO: Criar método de busca por ID.

    public Drone buscarPorId(Long idDrone) {
        return droneRepository.findById(idDrone)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Drone não encontrado."));
    }

    public DroneResponseDTO cadastrar(DroneRequestDTO dto) {
        Drone drone = new Drone();

        // ETAPA 1: copiar os dados recebidos no DTO para a entidade.
        drone.setIdentificador(dto.identificador());
        drone.setModelo(dto.modelo());
        drone.setAutonomiaMinutos(dto.autonomiaMinutos());
        drone.setDisponivel(dto.disponivel());

        // Caso não seja informado, o drone começa como disponível.
        drone.setDisponivel(dto.disponivel() != null ? dto.disponivel() : true);

        // TODO opcional: criar validações simples antes de salvar.
        Drone salvo = droneRepository.save(drone);
        return toResponse(salvo);
        }


    public DroneResponseDTO atualizar(Long idDrone, DroneRequestDTO dto) {

        Drone drone = buscarDrone(idDrone);

        drone.setIdentificador(dto.identificador());
        drone.setModelo(dto.modelo());
        drone.setAutonomiaMinutos(dto.autonomiaMinutos());
        drone.setDisponivel(dto.disponivel());
        drone.setDisponivel(dto.disponivel() != null ? dto.disponivel() : true);

        Drone atualizado = droneRepository.save(drone);
        return toResponse(atualizado);
    }

    public void deletar(Long idDrone) {
        Drone drone = buscarDrone(idDrone);

        // TODO opcional: impedir remoção se o drone tiver missões vinculadas.

        droneRepository.delete(drone);
    }

    public Drone buscarDrone(Long idDrone) {
        return droneRepository.findById(idDrone)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Drone não encontrado."));
    }

    private DroneResponseDTO toResponse(Drone drone) {
        return new DroneResponseDTO(
                drone.getIdDrone(),
                drone.getIdentificador(),
                drone.getModelo(),
                drone.getAutonomiaMinutos(),
                drone.getDisponivel()
        );
    }
}
