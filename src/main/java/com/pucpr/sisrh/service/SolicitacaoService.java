package com.pucpr.sisrh.service;

import com.pucpr.sisrh.dto.SolicitacaoDTO;
import com.pucpr.sisrh.mapper.SolicitacaoMapper;
import com.pucpr.sisrh.model.Empregado;
import com.pucpr.sisrh.model.Solicitacao;
import com.pucpr.sisrh.model.Usuario;
import com.pucpr.sisrh.repository.EmpregadoRepository;
import com.pucpr.sisrh.repository.SolicitacaoRepository;
import com.pucpr.sisrh.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SolicitacaoService {

    @Autowired
    private SolicitacaoRepository solicitacaoRepository;

    @Autowired
    private EmpregadoRepository empregadoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SolicitacaoMapper solicitacaoMapper;

    public SolicitacaoDTO criarSolicitacao(String matriculaEmpregado, String nomeUsuario, String descricao) {
        Optional<Empregado> empregado = empregadoRepository.findById(matriculaEmpregado);
        Optional<Usuario> usuario = usuarioRepository.findById(nomeUsuario);

        if (empregado.isEmpty()) {
            throw new RuntimeException("Empregado não encontrado: " + matriculaEmpregado);
        }

        if (usuario.isEmpty()) {
            throw new RuntimeException("Usuário não encontrado: " + nomeUsuario);
        }

        Solicitacao solicitacao = new Solicitacao();
        solicitacao.setEmpregado(empregado.get());
        solicitacao.setUsuario(usuario.get());
        solicitacao.setDescricao(descricao);

        Solicitacao salva = solicitacaoRepository.save(solicitacao);
        return solicitacaoMapper.toDTO(salva);
    }

    public List<SolicitacaoDTO> listarTodasSolicitacoes() {
        List<Solicitacao> solicitacoes = solicitacaoRepository.findAllWithEmpregadoAndUsuario();
        return solicitacaoMapper.toDTOList(solicitacoes);
    }

    public List<SolicitacaoDTO> buscarPorSituacao(String situacao) {
        List<Solicitacao> solicitacoes = solicitacaoRepository.findBySituacao(situacao);
        return solicitacaoMapper.toDTOList(solicitacoes);
    }

    public SolicitacaoDTO atualizarSituacao(Long id, String novaSituacao) {
        Optional<Solicitacao> solicitacao = solicitacaoRepository.findById(id);

        if (solicitacao.isEmpty()) {
            throw new RuntimeException("Solicitação não encontrada: " + id);
        }

        solicitacao.get().setSituacao(novaSituacao);
        Solicitacao atualizada = solicitacaoRepository.save(solicitacao.get());
        return solicitacaoMapper.toDTO(atualizada);
    }

    public List<SolicitacaoDTO> buscarPorEmpregado(String matricula) {
        List<Solicitacao> solicitacoes = solicitacaoRepository.findByEmpregadoMatricula(matricula);
        return solicitacaoMapper.toDTOList(solicitacoes);
    }

    public List<SolicitacaoDTO> buscarPorUsuario(String nomeUsuario) {
        List<Solicitacao> solicitacoes = solicitacaoRepository.findByUsuarioNome(nomeUsuario);
        return solicitacaoMapper.toDTOList(solicitacoes);
    }

    public boolean excluirSolicitacao(Long id) {
        if (solicitacaoRepository.existsById(id)) {
            solicitacaoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}