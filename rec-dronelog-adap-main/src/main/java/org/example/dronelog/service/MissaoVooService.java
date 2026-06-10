package org.example.dronelog.service;

import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Drone;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.repository.MissaoVooRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MissaoVooService {

    private final MissaoVooRepository missaoVooRepository;
    private final PilotoService pilotoService;
    private final DroneService droneService;

    public MissaoVooService(MissaoVooRepository missaoVooRepository,
                            PilotoService pilotoService,
                            DroneService droneService) {
        this.missaoVooRepository = missaoVooRepository;
        this.pilotoService = pilotoService;
        this.droneService = droneService;
    }

    public List<MissaoVooResponseDTO> listar(StatusMissao status, String localOperacao, LocalDate dataPrevista) {
        List<MissaoVoo> missoes;

        // ETAPA 1: aplicar apenas um filtro por vez para manter a lógica simples.
        // Depois, se quiser, o aluno pode melhorar para combinar filtros.
        if (status != null) {
            missoes = missaoVooRepository.findByStatus(status);
        } else if (localOperacao != null && !localOperacao.isBlank()) {
            missoes = missaoVooRepository.findByLocalOperacaoContainingIgnoreCase(localOperacao);
        } else if (dataPrevista != null) {
            missoes = missaoVooRepository.findByDataPrevista(dataPrevista);
        } else {
            missoes = missaoVooRepository.findAll();
        }

        return missoes.stream().map(this::toResponse).toList();
    }

    public MissaoVooResponseDTO cadastrar(MissaoVooRequestDTO dto) {
        MissaoVoo missao = new MissaoVoo();

        // ETAPA 2: preencher os dados simples.
        preencherDadosSimples(missao, dto);

        // ETAPA 3: buscar os vínculos pelos IDs recebidos no DTO.
        Piloto piloto = pilotoService.buscarPiloto(dto.pilotoId());
        Drone drone = droneService.buscarDrone(dto.droneId());

        missao.setPiloto(piloto);
        missao.setDrone(drone);

        MissaoVoo salva = missaoVooRepository.save(missao);
        return toResponse(salva);
    }

    public MissaoVooResponseDTO atualizar(Long id, MissaoVooRequestDTO dto) {
        MissaoVoo missao = buscarMissao(id);

        // ETAPA 4: atualizar os dados simples.
        preencherDadosSimples(missao, dto);

        // ETAPA 5: atualizar vínculos quando necessário.
        Piloto piloto = pilotoService.buscarPiloto(dto.pilotoId());
        Drone drone = droneService.buscarDrone(dto.droneId());

        missao.setPiloto(piloto);
        missao.setDrone(drone);

        MissaoVoo atualizada = missaoVooRepository.save(missao);
        return toResponse(atualizada);
    }

    public void deletar(Long idMissao) {
        MissaoVoo missao = buscarMissao(idMissao);
        missaoVooRepository.delete(missao);
    }

    public MissaoVoo buscarMissao(Long idMissao) {
        return missaoVooRepository.findById(idMissao)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão de voo não encontrada."));
    }

    private void preencherDadosSimples(MissaoVoo missao, MissaoVooRequestDTO dto) {
        missao.setTitulo(dto.titulo());
        missao.setLocalOperacao(dto.localOperacao());
        missao.setDataPrevista(dto.dataPrevista());
        missao.setAreaMapeadaKm2(dto.areaMapeadaKm2());

        // Caso não seja informado, a missão começa como planejada.
        missao.setStatus(dto.status() != null ? dto.status() : StatusMissao.PLANEJADA);
    }

    private MissaoVooResponseDTO toResponse(MissaoVoo missao) {
        return new MissaoVooResponseDTO(
                missao.getIdMissao(),
                missao.getTitulo(),
                missao.getLocalOperacao(),
                missao.getDataPrevista(),
                missao.getAreaMapeadaKm2(),
                missao.getStatus(),
                missao.getPiloto() != null ? missao.getPiloto().getIdPiloto() : null,
                missao.getPiloto() != null ? missao.getPiloto().getNome() : null,
                missao.getDrone() != null ? missao.getDrone().getIdDrone() : null,
                missao.getDrone() != null ? missao.getDrone().getIdentificador() : null
        );
    }
}
