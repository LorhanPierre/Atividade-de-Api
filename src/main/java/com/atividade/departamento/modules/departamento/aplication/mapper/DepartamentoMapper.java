package com.atividade.departamento.modules.departamento.aplication.mapper;

import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoRequestDto;
import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoResponseDto;
import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoResponseNoFuncionarioDto;
import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseDto;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseToDepartamentoDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DepartamentoMapper {

    public Departamento toEntity(DepartamentoRequestDto departamentoRequest){
        return new Departamento(
                departamentoRequest.nomeDepartamento(),
                departamentoRequest.sigla().toUpperCase()
        );
    }

    public DepartamentoResponseDto toResponse(Departamento departamento){
        List<FuncionarioResponseToDepartamentoDto> funcionarios = departamento.getFuncionarios()
                .stream().map(funcionario -> new FuncionarioResponseToDepartamentoDto(
                        funcionario.getId(),
                        funcionario.getNome(),
                        funcionario.getSalario()
                )).toList();

        return new DepartamentoResponseDto(
                departamento.getIdDepartamento(),
                departamento.getNomeDepartamento(),
                departamento.getSigla(),
                funcionarios
        );
    }

    public DepartamentoResponseNoFuncionarioDto toResponseNoFuncionario(Departamento departamento){
        return new DepartamentoResponseNoFuncionarioDto(
                departamento.getIdDepartamento(),
                departamento.getNomeDepartamento(),
                departamento.getSigla()
        );
    }
}
