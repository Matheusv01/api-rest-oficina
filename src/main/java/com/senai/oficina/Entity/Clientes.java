package com.senai.oficina.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Clientes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int idCliente;
    
    @NotNull
    private String nomeCLiente;

    @NotBlank
    private String numeroCliente;

    @CPF
    private String cpfCliente;

    @NotNull
    private String enderecoCliente;
}
