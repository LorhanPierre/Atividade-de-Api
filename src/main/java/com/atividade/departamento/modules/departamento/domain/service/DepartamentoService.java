package com.atividade.departamento.modules.departamento.domain.service;

import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoRequestDto;
import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoResponseDto;
import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoResponseNoFuncionarioDto;
import com.atividade.departamento.modules.departamento.aplication.mapper.DepartamentoMapper;
import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import com.atividade.departamento.modules.departamento.domain.repository.DepartamentoRepository;
import com.atividade.departamento.modules.funcionario.domain.repository.FuncionarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;
    private final DepartamentoMapper departamentoMapper;
    private final FuncionarioRepository funcionarioRepository;

    @Transactional
    public DepartamentoResponseNoFuncionarioDto criarDepartamento(DepartamentoRequestDto departamentoRequest){
        var novoDepartamento = departamentoMapper.toEntity(departamentoRequest);

        departamentoRepository.criarDepartamento(novoDepartamento);

        return departamentoMapper.toResponseNoFuncionario(novoDepartamento);
    }

    public List<DepartamentoResponseNoFuncionarioDto> listarDepartamentos(){
        var departamentos = departamentoRepository.listarDepartamentos();

        return departamentos.stream()
                .map(departamentoMapper::toResponseNoFuncionario)
                .toList();
    }

    public DepartamentoResponseDto buscarPorId(Long id){
        Departamento departamento = departamentoRepository.buscarDepartamentoPorId(id)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        return departamentoMapper.toResponse(departamento);
    }

    public List<DepartamentoResponseDto> listarDepartamentosComFuncionarios(Long id){

        var departamentos = departamentoRepository.listarDepartamentosPorId(id);
        for(Departamento dp: departamentos){
            dp.setFuncionarios(
                    funcionarioRepository.listarFuncionariosByIdDepartamento(id));
        }

        return departamentos.stream().map(departamentoMapper::toResponse).toList();
    }
}
