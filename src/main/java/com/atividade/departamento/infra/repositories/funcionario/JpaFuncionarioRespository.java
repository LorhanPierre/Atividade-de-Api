package com.atividade.departamento.infra.repositories.funcionario;

import com.atividade.departamento.modules.funcionario.domain.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaFuncionarioRespository extends JpaRepository<Funcionario, Long> {
    List<Funcionario> findByDepartamentoIdDepartamento(Long idDepartamentoId);
}
