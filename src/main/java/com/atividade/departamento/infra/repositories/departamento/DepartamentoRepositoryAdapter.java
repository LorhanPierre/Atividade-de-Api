package com.atividade.departamento.infra.repositories.departamento;

import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import com.atividade.departamento.modules.departamento.domain.repository.DepartamentoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Repository
public class DepartamentoRepositoryAdapter implements DepartamentoRepository {

    private final JpaDepartamentoRepository jpaDepartamentoRepository;

    @Override
    public Departamento criarDepartamento(Departamento departamento) {
        return jpaDepartamentoRepository.save(departamento);
    }

    @Override
    public List<Departamento> listarDepartamentos() {

        return jpaDepartamentoRepository.findAll();
    }

    @Override
    public List<Departamento> listarDepartamentosPorId(Long id) {
        return jpaDepartamentoRepository.findAllByIdDepartamento(id);
    }

    @Override
    public Optional<Departamento> buscarDepartamentoPorId(Long id) {
        return jpaDepartamentoRepository.findById(id);
    }
}
