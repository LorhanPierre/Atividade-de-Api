package com.atividade.departamento.modules.funcionario.domain.repository;

import com.atividade.departamento.modules.funcionario.domain.entity.Funcionario;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository {

    List<Funcionario> listarFuncionariosByIdDepartamento(Long id);

    List<Funcionario> listarFuncionarios();

    Funcionario salvarFuncionario(Funcionario novoFuncionario);

}
