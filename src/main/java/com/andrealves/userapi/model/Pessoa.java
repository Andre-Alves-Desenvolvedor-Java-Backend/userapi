package com.andrealves.userapi.model;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Pessoa {
    private String nome;
    private String email;
    private String telefone;
    private String endereco;
}
