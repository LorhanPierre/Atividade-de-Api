package com.atividade.departamento.infra.repositories.departamento;

import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaDepartamentoRepository extends JpaRepository<Departamento, Long>{
    List<Departamento> findAllByIdDepartamento(Long id);
}
