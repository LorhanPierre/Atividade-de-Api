package com.atividade.departamento.modules.departamento.domain.repository;

import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartamentoRepository {

    Departamento criarDepartamento(Departamento departamento);

    List<Departamento> listarDepartamentos();

    List<Departamento> listarDepartamentosPorId(Long id);

    Optional<Departamento> buscarDepartamentoPorId(Long id);


}
