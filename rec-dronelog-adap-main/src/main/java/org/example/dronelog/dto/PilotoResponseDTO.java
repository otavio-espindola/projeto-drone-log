package org.example.dronelog.dto;

public record PilotoResponseDTO (
        //TODO: Devolver dados do piloto.

         Long idPiloto,
         String nome,
         String registroAnac,
         String email,
         Boolean ativo
) {
}
