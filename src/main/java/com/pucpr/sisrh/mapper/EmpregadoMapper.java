package com.pucpr.sisrh.mapper;

import com.pucpr.sisrh.dto.EmpregadoDTO;
import com.pucpr.sisrh.dto.EmpregadoSimplesDTO;
import com.pucpr.sisrh.dto.SolicitacaoDTO;
import com.pucpr.sisrh.model.Empregado;
import com.pucpr.sisrh.model.Solicitacao; // Adicione este import
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmpregadoMapper {

    public EmpregadoDTO toDTO(Empregado empregado) {
        if (empregado == null) return null;

        EmpregadoDTO dto = new EmpregadoDTO();
        dto.setMatricula(empregado.getMatricula());
        dto.setNome(empregado.getNome());
        dto.setAdmissao(empregado.getAdmissao());
        dto.setDesligamento(empregado.getDesligamento());
        dto.setSalario(empregado.getSalario());

        // Converter solicitações se existirem
        if (empregado.getSolicitacoes() != null) {
            dto.setSolicitacoes(
                    empregado.getSolicitacoes().stream()
                            .map(this::solicitacaoToDTO)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    public EmpregadoSimplesDTO toSimplesDTO(Empregado empregado) {
        if (empregado == null) return null;

        return new EmpregadoSimplesDTO(
                empregado.getMatricula(),
                empregado.getNome(),
                empregado.getAdmissao(),
                empregado.getSalario()
        );
    }

    public SolicitacaoDTO solicitacaoToDTO(Solicitacao solicitacao) {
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

    public List<EmpregadoDTO> toDTOList(List<Empregado> empregados) {
        return empregados.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<EmpregadoSimplesDTO> toSimplesDTOList(List<Empregado> empregados) {
        return empregados.stream()
                .map(this::toSimplesDTO)
                .collect(Collectors.toList());
    }

    public Empregado toEntity(EmpregadoDTO dto) {
        if (dto == null) return null;
        Empregado empregado = new Empregado();
        empregado.setMatricula(dto.getMatricula());
        empregado.setNome(dto.getNome());
        empregado.setAdmissao(dto.getAdmissao());
        empregado.setDesligamento(dto.getDesligamento());
        empregado.setSalario(dto.getSalario());
        // Não setar solicitações ao criar
        return empregado;
    }
}