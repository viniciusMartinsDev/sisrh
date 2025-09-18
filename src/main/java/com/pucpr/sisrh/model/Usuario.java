package com.pucpr.sisrh.model;

import jakarta.persistence.*;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @Column(name = "nome")
    private String nome;

    @Column(name = "tipo", nullable = false)
    private String tipo;

    @Column(name = "perfil", nullable = false)
    private String perfil;

    @Column(name = "senha", nullable = false)
    private String senha;

    // Relacionamento One-to-Many com Solicitacao
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Solicitacao> solicitacoes;
}