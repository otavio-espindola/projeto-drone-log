package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.service.MissaoVooService;
import org.example.dronelog.service.PilotoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//TODO: transformar em bean de controller, com endpoint próprio
//TODO: costumizar swagger.

@RestController
@RequestMapping("/piloto")
public class PilotoController {

    private final PilotoService pilotoService;

    public PilotoController(PilotoService pilotoService) {
        this.pilotoService = pilotoService;
    }

    @Operation(summary = "Lista pilotos, com filtro opcional por nome")
    @GetMapping
    public List<PilotoResponseDTO> listar(@RequestParam(required = false) String nome) {
        return pilotoService.listar(nome);
    }
    @Operation(summary = "Busca o piloto por ID")
    @GetMapping("/{id}")
    public PilotoResponseDTO buscarPorId(@PathVariable Long id) {
        return pilotoService.buscarPorId(id);
    }

    @Operation(summary = "Cadastra o piloto")
    @PostMapping
    public PilotoResponseDTO cadastrar(@RequestBody PilotoRequestDTO dto) {
        return pilotoService.cadastrar(dto);
    }

    @Operation(summary = "Atualiza o cadastro do piloto")
    @PutMapping("/{id}")
    public PilotoResponseDTO atualizar(@RequestBody Long id, PilotoRequestDTO dto) {
        return pilotoService.atualizar(id, dto);
    }

    @Operation(summary = "Remove um piloto do sistema")
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        pilotoService.deletar(id);
    }

    //TODO: criar endpoint para operações relacionadas aos drones.
}
