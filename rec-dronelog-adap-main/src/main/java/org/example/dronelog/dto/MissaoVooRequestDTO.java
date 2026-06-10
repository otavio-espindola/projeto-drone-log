package org.example.dronelog.dto;

import org.example.dronelog.model.StatusMissao;

import java.time.LocalDate;

public record MissaoVooRequestDTO(
        String titulo,
        String localOperacao,
        LocalDate dataPrevista,
        Double areaMapeadaKm2,
        StatusMissao status,
        Long pilotoId,
        Long droneId
) {
}
