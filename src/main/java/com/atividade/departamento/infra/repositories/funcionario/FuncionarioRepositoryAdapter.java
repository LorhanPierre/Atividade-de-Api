package com.atividade.departamento.infra.repositories.funcionario;

import com.atividade.departamento.modules.funcionario.domain.entity.Funcionario;
import com.atividade.departamento.modules.funcionario.domain.repository.FuncionarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class FuncionarioRepositoryAdapter implements FuncionarioRepository {

    private final JpaFuncionarioRespository jpaFuncionarioRespository;

    @Override
    public List<Funcionario> listarFuncionariosByIdDepartamento(Long id) {
        return jpaFuncionarioRespository.findByDepartamentoIdDepartamento(id);
    }

    @Override
    public List<Funcionario> listarFuncionarios() {
        return jpaFuncionarioRespository.findAll();
    }

    @Override
    public Funcionario salvarFuncionario(Funcionario novoFuncionario) {
        return jpaFuncionarioRespository.save(novoFuncionario);
    }

}
