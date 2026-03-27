package com.atividade.departamento.modules.funcionario.domain.entity;

import com.atividade.departamento.modules.departamento.domain.entity.Departamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "Funcionario")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_funcionario", nullable = false)
    private String nome;

    @Column(name = "salario", nullable = false)
    private Double salario;

    @ManyToOne
    @JoinColumn(name = "idDepartamento")
    private Departamento departamento;

    public Funcionario(String nome, Double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void toUpdate(String nome, Double salario){
        if (!nome.isBlank()){
            this.nome = nome;
        }
        if (salario != null){
            this.salario = salario;
        }
    }
}
