package com.atividade.departamento.modules.departamento.aplication.dtos;

import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseDto;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseToDepartamentoDto;
import com.atividade.departamento.modules.funcionario.domain.entity.Funcionario;

import java.util.List;

public record DepartamentoResponseDto(
         Long idDepartamento,
         String nomeDepartamento,
         String sigla,
         List<FuncionarioResponseToDepartamentoDto> funcionarios
) {
}
