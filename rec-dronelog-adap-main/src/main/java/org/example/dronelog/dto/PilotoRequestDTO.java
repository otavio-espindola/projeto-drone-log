package org.example.dronelog.dto;

public record PilotoRequestDTO(
        String nome,
        String registroAnac,
        String email,
        Boolean ativo
        //TODO: Pedir dados do piloto.
) {
}
