package com.atividade.departamento.modules.funcionario.domain.service;

import com.atividade.departamento.modules.departamento.domain.repository.DepartamentoRepository;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioRequestDto;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseDto;
import com.atividade.departamento.modules.funcionario.aplication.mapper.FuncionarioMapper;
import com.atividade.departamento.modules.funcionario.domain.repository.FuncionarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final FuncionarioMapper funcionarioMapper;
    private final DepartamentoRepository departamentoRepository;

    @Transactional
    public FuncionarioResponseDto salvarFuncionario(FuncionarioRequestDto funcionarioRequest){
        var departamento = departamentoRepository.buscarDepartamentoPorId(funcionarioRequest.idDepartamento())
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado, verifique se o ID realmente existe"));

        var newFuncionario = funcionarioMapper.toEntity(funcionarioRequest);

        newFuncionario.setDepartamento(departamento);

        funcionarioRepository.salvarFuncionario(newFuncionario);

        return funcionarioMapper.toResponse(newFuncionario);
    }

    public List<FuncionarioResponseDto> listarFuncionario(){
        var funcionarios = funcionarioRepository.listarFuncionarios();

        return funcionarios.stream().map(funcionarioMapper::toResponse).toList();
    }

    public List<FuncionarioResponseDto> listarFuncionarioPorIdDepartamento(Long id){
        var funcionarios = funcionarioRepository.listarFuncionariosByIdDepartamento(id);

        return funcionarios.stream().map(funcionarioMapper::toResponse).toList();
    }

}
