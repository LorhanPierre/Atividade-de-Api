package com.atividade.departamento.modules.funcionario.aplication.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FuncionarioRequestDto(

        @NotNull
        String nome,

        @Positive
        @Min(value = 1420)
        Double salario,

        @Positive
        Long idDepartamento

) {
}
