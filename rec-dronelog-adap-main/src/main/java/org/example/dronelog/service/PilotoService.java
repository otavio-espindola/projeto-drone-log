package org.example.dronelog.service;

import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.repository.DroneRepository;
import org.example.dronelog.repository.PilotoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PilotoService {

    //TODO: Criar construtor de acordo com o repository

    private final PilotoRepository pilotoRepository;

    public PilotoService(PilotoRepository pilotoRepository) {
        this.pilotoRepository = pilotoRepository;
    }


    public List<PilotoResponseDTO> listar(String nome) {
        List<Piloto> pilotos;

        // ETAPA 1: se vier nome na URL, filtra. Se não vier, lista todos.
        if (nome == null || nome.isBlank()) {
            pilotos = pilotoRepository.findAll();
        } else {
            pilotos = pilotoRepository.findByNome(nome);
            // pilotos = pilotoRepository. filtro de achar pelo nome;
        }

        return pilotos
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public PilotoResponseDTO buscarPorId(Long id) {
        Piloto piloto = buscarPiloto(id);
        return toResponse(piloto);
    }

    public PilotoResponseDTO cadastrar(PilotoRequestDTO dto) {
        Piloto piloto = new Piloto();

        // ETAPA 2: transportar os dados do DTO para a entidade.
        preencherDados(piloto, dto);

        Piloto salvo = pilotoRepository.save(piloto);
        return toResponse(salvo);
    }

    public PilotoResponseDTO atualizar(Long id, PilotoRequestDTO dto) {
        Piloto piloto = buscarPiloto(id);

        // ETAPA 3: atualizar o registro encontrado, sem criar outro objeto.
        preencherDados(piloto, dto);

        Piloto atualizado = pilotoRepository.save(piloto);
        return toResponse(atualizado);
    }

    public void deletar(Long id) {
        Piloto piloto = buscarPiloto(id);

        // TODO opcional: impedir remoção se o piloto tiver missões vinculadas.
        pilotoRepository.delete(piloto);
    }

    public Piloto buscarPiloto(Long id) {
        return pilotoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Piloto não encontrado."));
    }

    private void preencherDados(Piloto piloto, PilotoRequestDTO dto) {
        piloto.setNome(dto.nome());
        piloto.setRegistroAnac(dto.registroAnac());
        piloto.setEmail(dto.email());

        // Caso não seja informado, o piloto começa como ativo.
        piloto.setAtivo(dto.ativo() != null ? dto.ativo() : true);
    }

    private PilotoResponseDTO toResponse(Piloto piloto) {
        return new PilotoResponseDTO(

                piloto.getIdPiloto(),
                piloto.getNome(),
                piloto.getRegistroAnac(),
                piloto.getEmail(),
                piloto.getAtivo()

                //TODO: Ajustar com os atributos corretos.
        );
    }
}
