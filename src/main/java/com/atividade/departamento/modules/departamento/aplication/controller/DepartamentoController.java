package com.atividade.departamento.modules.departamento.aplication.controller;

import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoRequestDto;
import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoResponseDto;
import com.atividade.departamento.modules.departamento.aplication.dtos.DepartamentoResponseNoFuncionarioDto;
import com.atividade.departamento.modules.departamento.domain.service.DepartamentoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/departamentos")
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    @PostMapping
    public ResponseEntity<DepartamentoResponseNoFuncionarioDto> criarDepartamento(
            @Valid @RequestBody DepartamentoRequestDto departamentoRequest
            ){
        var novoDepartamento = departamentoService.criarDepartamento(departamentoRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoDepartamento);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<DepartamentoResponseDto>> listarDepartamentoPorId(
            @PathVariable Long id
    ){
        var departamentos = departamentoService.listarDepartamentosComFuncionarios(id);

        return ResponseEntity.ok().body(departamentos);
    }
}
