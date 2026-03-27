package com.atividade.departamento.modules.funcionario.aplication.mapper;

import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioRequestDto;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseDto;
import com.atividade.departamento.modules.funcionario.domain.entity.Funcionario;
import org.springframework.stereotype.Component;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioRequestDto funcionarioRequest){
        return new Funcionario(
                funcionarioRequest.nome(),
                funcionarioRequest.salario()
        );
    }

    public FuncionarioResponseDto toResponse(Funcionario funcionario){
        return new FuncionarioResponseDto(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getSalario(),
                funcionario.getDepartamento().getSigla()
        );
    }
}
