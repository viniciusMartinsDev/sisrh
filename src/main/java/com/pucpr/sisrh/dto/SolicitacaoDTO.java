package com.pucpr.sisrh.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitacaoDTO {
    private Long id;
    private LocalDate dataSolicitacao;
    private String descricao;
    private String situacao;
    private String empregadoMatricula;
    private String empregadoNome;
    private String usuarioNome;
}
