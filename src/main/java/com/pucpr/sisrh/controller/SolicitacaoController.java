package com.pucpr.sisrh.controller;

import com.pucpr.sisrh.dto.SolicitacaoDTO;
import com.pucpr.sisrh.model.Solicitacao;
import com.pucpr.sisrh.service.SolicitacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/solicitacoes")
@CrossOrigin(origins = "*")
public class SolicitacaoController {

    @Autowired
    private SolicitacaoService solicitacaoService;

    @GetMapping
    public ResponseEntity<List<SolicitacaoDTO>> listarTodas() {
        List<SolicitacaoDTO> solicitacoes = solicitacaoService.listarTodasSolicitacoes();
        return ResponseEntity.ok(solicitacoes);
    }

    @PostMapping
    public ResponseEntity<SolicitacaoDTO> criarSolicitacao(@RequestBody Map<String, String> request) {
        SolicitacaoDTO solicitacao = solicitacaoService.criarSolicitacao(
                request.get("matriculaEmpregado"),
                request.get("nomeUsuario"),
                request.get("descricao"));
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitacao);
    }

    @GetMapping("/situacao/{situacao}")
    public ResponseEntity<List<SolicitacaoDTO>> buscarPorSituacao(@PathVariable String situacao) {
        List<SolicitacaoDTO> solicitacoes = solicitacaoService.buscarPorSituacao(situacao);
        return ResponseEntity.ok(solicitacoes);
    }

    @PutMapping("/{id}/situacao")
    public ResponseEntity<SolicitacaoDTO> atualizarSituacao(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String situacao = request.get("situacao");
        if (situacao == null || situacao.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        SolicitacaoDTO solicitacao = solicitacaoService.atualizarSituacao(id, situacao);
        return ResponseEntity.ok(solicitacao);
    }

    @GetMapping("/empregado/{matricula}")
    public ResponseEntity<List<SolicitacaoDTO>> buscarPorEmpregado(@PathVariable String matricula) {
        List<SolicitacaoDTO> solicitacoes = solicitacaoService.buscarPorEmpregado(matricula);
        return ResponseEntity.ok(solicitacoes);
    }

    @GetMapping("/usuario/{nomeUsuario}")
    public ResponseEntity<List<SolicitacaoDTO>> buscarPorUsuario(@PathVariable String nomeUsuario) {
        List<SolicitacaoDTO> solicitacoes = solicitacaoService.buscarPorUsuario(nomeUsuario);
        return ResponseEntity.ok(solicitacoes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluirSolicitacao(@PathVariable Long id) {
        boolean removida = solicitacaoService.excluirSolicitacao(id);
        if (removida) {
            String mensagem = "Solicitação de ID " + id + " foi excluída com sucesso.";
            return ResponseEntity.ok(mensagem);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}