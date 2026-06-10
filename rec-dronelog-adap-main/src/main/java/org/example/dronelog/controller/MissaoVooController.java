package org.example.dronelog.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.service.MissaoVooService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Missões de Voo", description = "Rotas para acompanhamento das missões")
@RestController
@RequestMapping("/missoes")
public class MissaoVooController {

    private final MissaoVooService missaoVooService;

    public MissaoVooController(MissaoVooService missaoVooService) {
        this.missaoVooService = missaoVooService;
    }

    //TODO: criar endpoint para cadastrar missão.

    @Operation(summary = "Cadastra uma missão nova")
    @PostMapping
    public MissaoVooResponseDTO cadastrar(@RequestBody MissaoVooRequestDTO dto) {
        return missaoVooService.cadastrar(dto);
    }

    @Operation(summary = "Lista missões, com filtros opcionais")
    @GetMapping
    public List<MissaoVooResponseDTO> listar(
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false) String localOperacao,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataPrevista
    ) {
        return missaoVooService.listar(status, localOperacao, dataPrevista);
    }

    @Operation(summary = "Atualiza uma missão existente")
    @PutMapping("/{id}")
    public MissaoVooResponseDTO atualizar(@PathVariable Long id, @RequestBody MissaoVooRequestDTO dto) {
        return missaoVooService.atualizar(id, dto);
    }

    @Operation(summary = "Remove uma missão")
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        missaoVooService.deletar(id);}

    @Operation(summary = "Busca uma missão pelo ID")
    @GetMapping("/{id}")
    public MissaoVoo buscarMissao(Long idMissao) {
        return missaoVooService.buscarMissao(idMissao);
    }
}
