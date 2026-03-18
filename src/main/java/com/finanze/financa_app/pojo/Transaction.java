package com.finanze.financa_app.pojo;

import com.finanze.financa_app.pojo.enums.TipoCategoria;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "transacoes")

// tabela probanco de dados

/*
Descriçao da categoria

valor
tipo
descricao
data
categoria_id
usuario_id
 */
public class Transaction implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // valor da transação
    @Column(name = "valor")
    private BigDecimal valor;

    // receita ou despesa
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private TipoCategoria tipo;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "data")
    private LocalDate data;

    // relacionamento com categoria
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Category categoria;

    // relacionamento com usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private User usuario;
}