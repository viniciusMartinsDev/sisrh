package com.pucpr.sisrh.repository;

import com.pucpr.sisrh.model.Empregado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EmpregadoRepository extends JpaRepository<Empregado, String> {

    List<Empregado> findByNomeContainingIgnoreCase(String nome);

    List<Empregado> findByDesligamentoIsNull(); // Empregados ativos

    @Query("SELECT e FROM Empregado e WHERE e.salario > ?1")
    List<Empregado> findBySalarioMaiorQue(BigDecimal salario);
}