package com.finanze.financa_app.pojo;

import com.finanze.financa_app.pojo.enums.Status;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.io.Serializable;

@Data
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "usuarios")

// tabela pro banco de dados

/*
Descriçao do usuario

id
cargo
email
nome
numero_contato
senha
senha
status
 */

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // pk
    private Integer id;

    @Column(name = "nome") // ex: Nome Sobrenome
    private String nome;

    @Column(name = "numero_contato") // (DD) XXXX-XXXX
    private String numeroContato;

    @Column(name = "email", unique = true) // email tem que ser unico
    private String email;

    @Column(name = "CPF", unique = true) // CPF tem que ser unico
    private String CPF;

    @Column(name = "senha")
    private String senha;

    // ativo ou inativo
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @Column(name = "cargo") // usuario ou admin
    private String cargo;

}
