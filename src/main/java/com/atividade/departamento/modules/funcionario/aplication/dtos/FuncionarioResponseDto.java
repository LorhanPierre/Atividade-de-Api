package com.atividade.departamento.modules.funcionario.aplication.dtos;

import com.atividade.departamento.modules.departamento.domain.entity.Departamento;

public record FuncionarioResponseDto(
            Long id,
            String nome,
            Double salario,
            String departamento
) {

}
