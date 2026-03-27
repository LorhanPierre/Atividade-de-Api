package com.atividade.departamento.modules.funcionario.aplication.controller;

import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioRequestDto;
import com.atividade.departamento.modules.funcionario.aplication.dtos.FuncionarioResponseDto;
import com.atividade.departamento.modules.funcionario.domain.service.FuncionarioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @PostMapping
    public ResponseEntity<FuncionarioResponseDto> criarFuncionario(
            @Valid @RequestBody FuncionarioRequestDto funcionarioRequest
            ){
        var novoFuncionario = funcionarioService.salvarFuncionario(funcionarioRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoFuncionario);
    }

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDto>> listarFuncionarios(){
        var funcionarios = funcionarioService.listarFuncionario();

        return ResponseEntity.ok().body(funcionarios);
    }

    @GetMapping("/{idDepartamento}")
    public ResponseEntity<List<FuncionarioResponseDto>> listarFuncionarios(
            @PathVariable Long idDepartamento
    ){
        var funcionarios = funcionarioService.listarFuncionarioPorIdDepartamento(idDepartamento);

        return ResponseEntity.ok().body(funcionarios);
    }
}
