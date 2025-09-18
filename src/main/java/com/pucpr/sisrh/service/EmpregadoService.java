package com.pucpr.sisrh.service;

import com.pucpr.sisrh.dto.EmpregadoDTO;
import com.pucpr.sisrh.mapper.EmpregadoMapper;
import com.pucpr.sisrh.model.Empregado;
import com.pucpr.sisrh.repository.EmpregadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpregadoService {

    @Autowired
    private EmpregadoRepository empregadoRepository;

    @Autowired
    private EmpregadoMapper empregadoMapper;

    public List<EmpregadoDTO> listarTodos() {
        List<Empregado> empregados = empregadoRepository.findAll();
        return empregadoMapper.toDTOList(empregados);
    }

    public EmpregadoDTO buscarPorMatricula(String matricula) {
        Empregado empregado = empregadoRepository.findById(matricula).orElse(null);
        return empregado != null ? empregadoMapper.toDTO(empregado) : null;
    }

    public EmpregadoDTO criarEmpregado(EmpregadoDTO empregadoDTO) {
        Empregado empregado = empregadoMapper.toEntity(empregadoDTO);
        empregado = empregadoRepository.save(empregado);
        return empregadoMapper.toDTO(empregado);
    }

    public boolean excluirEmpregado(String matricula) {
        if (empregadoRepository.existsById(matricula)) {
            empregadoRepository.deleteById(matricula);
            return true;
        }
        return false;
    }
}