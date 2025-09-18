package com.pucpr.sisrh.controller;

import com.pucpr.sisrh.dto.EmpregadoDTO;
import com.pucpr.sisrh.service.EmpregadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empregados")
@CrossOrigin(origins = "*")
public class EmpregadoController {

    @Autowired
    private EmpregadoService empregadoService;

    @GetMapping
    public ResponseEntity<List<EmpregadoDTO>> listarTodos() {
        List<EmpregadoDTO> empregados = empregadoService.listarTodos();
        return ResponseEntity.ok(empregados);
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<EmpregadoDTO> buscarPorMatricula(@PathVariable String matricula) {
        EmpregadoDTO empregado = empregadoService.buscarPorMatricula(matricula);
        if (empregado != null) {
            return ResponseEntity.ok(empregado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<EmpregadoDTO> criarEmpregado(@RequestBody EmpregadoDTO empregadoDTO) {
        EmpregadoDTO criado = empregadoService.criarEmpregado(empregadoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @DeleteMapping("/{matricula}")
    public ResponseEntity<String> excluirEmpregado(@PathVariable String matricula) {
        boolean removido = empregadoService.excluirEmpregado(matricula);
        if (removido) {
            String mensagem = "Empregado de matrícula " + matricula + " foi excluído com sucesso.";
            return ResponseEntity.ok(mensagem);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}