package com.pucpr.sisrh.repository;

import com.pucpr.sisrh.model.Solicitacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {

    List<Solicitacao> findBySituacao(String situacao);

    List<Solicitacao> findByEmpregadoMatricula(String matricula);

    List<Solicitacao> findByUsuarioNome(String nomeUsuario);

    @Query("SELECT s FROM Solicitacao s JOIN FETCH s.empregado JOIN FETCH s.usuario")
    List<Solicitacao> findAllWithEmpregadoAndUsuario();

    @Query("SELECT s FROM Solicitacao s WHERE s.empregado.nome LIKE %?1%")
    List<Solicitacao> findByEmpregadoNomeContaining(String nomeEmpregado);
}