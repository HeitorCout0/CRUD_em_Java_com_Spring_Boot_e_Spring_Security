package com.estudosJava.Heitor.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

@Entity
@Table(name = "campeoes")

public class Campeao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Id;

    @NotBlank(message = "Nome não pode ser vazio ou nulo")
    private String nome;


    private String funcao;

    private String elo;

    public UUID getId() {
        return Id;
    }

    public String getNome() {
        return nome;
    }

    public String getElo() {
        return elo;
    }

    public String getFuncao() {
        return funcao;
    }
}
