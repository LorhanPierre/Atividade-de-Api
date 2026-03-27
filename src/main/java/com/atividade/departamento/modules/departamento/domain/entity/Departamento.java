package com.atividade.departamento.modules.departamento.domain.entity;

import com.atividade.departamento.modules.funcionario.domain.entity.Funcionario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "Departamento")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDepartamento;

    @Column(nullable = false)
    private String nomeDepartamento;

    @Column(nullable = false)
    private String sigla;

    @OneToMany(mappedBy = "departamento")
    private List<Funcionario> funcionarios;

    public Departamento(String nomeDepartamento, String sigla) {
        this.nomeDepartamento = nomeDepartamento;
        this.sigla = sigla;
    }

    public void toUpdate(String nomeDepartamento, String sigla){
        if (!nomeDepartamento.isBlank()){
            this.nomeDepartamento = nomeDepartamento;
        }
        if (!sigla.isBlank()){
            this.sigla = sigla;
        }
    }
}
