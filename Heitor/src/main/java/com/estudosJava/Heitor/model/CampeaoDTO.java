// model/CampeaoDTO.java
package com.estudosJava.Heitor.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor  // Lombok: gera construtor com todos os campos
public class CampeaoDTO {
    private String nome;
    private String elo;
}