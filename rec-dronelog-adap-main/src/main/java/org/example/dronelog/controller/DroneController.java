package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.dronelog.dto.DroneRequestDTO;
import org.example.dronelog.dto.DroneResponseDTO;
import org.example.dronelog.model.Drone;
import org.example.dronelog.service.DroneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Drones", description = "Rotas para gerenciamento de drones")
@RestController
@RequestMapping("/drones")
public class DroneController {

    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    @Operation(summary = "Lista drones, com filtro opcional por disponibilidade")
    @GetMapping
    public List<DroneResponseDTO> listar(@RequestParam(required = false) Boolean disponivel) {
        return droneService.listar(disponivel);
    }

    @Operation(summary = "Busca um drone por ID")
    @GetMapping("/{id}")
    public Drone buscarPorId(@PathVariable Long id) {
        return droneService.buscarPorId(id);
    }

    @Operation(summary = "Cadastra um novo drone")
    @PostMapping
    public DroneResponseDTO cadastrar(@RequestBody DroneRequestDTO dto) {
        return droneService.cadastrar(dto);
    }

    @Operation(summary = "Atualiza um drone existente")
    @PutMapping("/{id}")
    public DroneResponseDTO atualizar(@PathVariable Long id, @RequestBody DroneRequestDTO dto) {
        return droneService.atualizar(id, dto);
    }
    @Operation(summary = "Remove um drone")
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long idDrone) {
        droneService.deletar(idDrone);
    }
    //TODO: criar endpoint para deletar drone, e para buscar por id.
}
