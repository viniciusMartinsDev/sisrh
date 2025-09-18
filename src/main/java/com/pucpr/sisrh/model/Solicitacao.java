package com.pucpr.sisrh.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "solicitacao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Solicitacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_solicitacao", nullable = false)
    private LocalDate dataSolicitacao = LocalDate.now();

    @Column(name = "descricao", nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "situacao", nullable = false)
    private String situacao = "Pendente";

    // Relacionamento Many-to-One com Empregado
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empregado_matricula", nullable = false,
            foreignKey = @ForeignKey(name = "fk_solicitacao_empregado"))
    private Empregado empregado;

    // Relacionamento Many-to-One com Usuario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_nome", nullable = false,
            foreignKey = @ForeignKey(name = "fk_solicitacao_usuario"))
    private Usuario usuario;
}