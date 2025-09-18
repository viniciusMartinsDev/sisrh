package com.pucpr.sisrh.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "empregado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empregado {

    @Id
    @Column(name = "matricula")
    private String matricula;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "admissao", nullable = false)
    private LocalDate admissao;

    @Column(name = "desligamento")
    private LocalDate desligamento;

    @Column(name = "salario", nullable = false, precision = 10, scale = 2)
    private BigDecimal salario;

    // Relacionamento One-to-Many com Solicitacao
    @OneToMany(mappedBy = "empregado", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Solicitacao> solicitacoes;
}