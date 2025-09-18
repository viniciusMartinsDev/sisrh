package com.pucpr.sisrh.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpregadoDTO {
    private String matricula;
    private String nome;
    private LocalDate admissao;
    private LocalDate desligamento;
    private BigDecimal salario;
    private List<SolicitacaoDTO> solicitacoes;
}