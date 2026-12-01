package com.senai.oficina.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Servicos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idServico;
    @NotNull
    private int idMecanico;
    @NotNull
    private int idVeiculo;
    @NotNull
    private int idPeca;
    @NotBlank
    private Integer preco;
    @NotNull
    private String descricao;
}
