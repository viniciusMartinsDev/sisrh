package com.pucpr.sisrh.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitacaoSimplesDTO {
    private Long id;
    private LocalDate dataSolicitacao;
    private String descricao;
    private String situacao;
}