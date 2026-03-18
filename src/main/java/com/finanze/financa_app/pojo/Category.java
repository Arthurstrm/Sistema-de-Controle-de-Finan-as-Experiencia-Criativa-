package com.finanze.financa_app.pojo;

import com.finanze.financa_app.pojo.enums.Status;
import com.finanze.financa_app.pojo.enums.TipoCategoria;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.io.Serializable;

@Data
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "categorias")

// tabela probanco de dados

/*
Descriçao da categoria

id
nome
descricao
tipo
status
 */

public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // pk
    private Integer id;

    @Column(name = "nome") // ex: alimentaçao, transporte, salario, etc
    private String nome;

    @Column(name = "descricao")
    private String descricao;

    // pode ter dois tipos: Receita e Despesa
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private TipoCategoria tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status; // ativo ou inativo

}
