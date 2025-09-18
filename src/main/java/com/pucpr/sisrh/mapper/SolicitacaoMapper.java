package com.pucpr.sisrh.mapper;

import com.pucpr.sisrh.dto.SolicitacaoDTO;
import com.pucpr.sisrh.dto.SolicitacaoSimplesDTO;
import com.pucpr.sisrh.model.Solicitacao;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SolicitacaoMapper {

    public SolicitacaoDTO toDTO(Solicitacao solicitacao) {
        if (solicitacao == null) return null;

        return new SolicitacaoDTO(
                solicitacao.getId(),
                solicitacao.getDataSolicitacao(),
                solicitacao.getDescricao(),
                solicitacao.getSituacao(),
                solicitacao.getEmpregado() != null ? solicitacao.getEmpregado().getMatricula() : null,
                solicitacao.getEmpregado() != null ? solicitacao.getEmpregado().getNome() : null,
                solicitacao.getUsuario() != null ? solicitacao.getUsuario().getNome() : null
        );
    }

    public SolicitacaoSimplesDTO toSimplesDTO(Solicitacao solicitacao) {
        if (solicitacao == null) return null;

        return new SolicitacaoSimplesDTO(
                solicitacao.getId(),
                solicitacao.getDataSolicitacao(),
                solicitacao.getDescricao(),
                solicitacao.getSituacao()
        );
    }

    public List<SolicitacaoDTO> toDTOList(List<Solicitacao> solicitacoes) {
        return solicitacoes.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<SolicitacaoSimplesDTO> toSimplesDTOList(List<Solicitacao> solicitacoes) {
        return solicitacoes.stream()
                .map(this::toSimplesDTO)
                .collect(Collectors.toList());
    }

    public Solicitacao toEntity(SolicitacaoDTO dto) {
        if (dto == null) return null;

        Solicitacao solicitacao = new Solicitacao();
        solicitacao.setId(dto.getId());
        solicitacao.setDataSolicitacao(dto.getDataSolicitacao());
        solicitacao.setDescricao(dto.getDescricao());
        solicitacao.setSituacao(dto.getSituacao());

        // Empregado e Usuario devem ser setados pelo service
        return solicitacao;
    }
}