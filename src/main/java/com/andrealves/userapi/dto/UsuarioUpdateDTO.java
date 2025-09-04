package com.andrealves.userapi.dto;

import lombok.Data;

@Data
public class UsuarioUpdateDTO {
    private String nome;
    private String email;
    private String telefone;
    private String endereco;
}
