package com.atividade.departamento.modules.departamento.aplication.dtos;

import jakarta.validation.constraints.Max;
import org.hibernate.validator.constraints.Length;

public record DepartamentoRequestDto(

        String nomeDepartamento,
        @Length(max = 3)
        String sigla

) {
}
