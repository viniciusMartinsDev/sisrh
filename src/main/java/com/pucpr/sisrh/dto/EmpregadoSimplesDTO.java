package com.pucpr.sisrh.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpregadoSimplesDTO {
    private String matricula;
    private String nome;
    private LocalDate admissao;
    private BigDecimal salario;
}