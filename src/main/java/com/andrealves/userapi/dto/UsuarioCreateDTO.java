package com.andrealves.userapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsuarioCreateDTO {

    @NotBlank(message = "O nome é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Formato de e-mail inválido.")
    private String email;

    @NotBlank(message = "O telefone é obrigatório.")
    @Size(min = 10, max = 15, message = "O telefone deve ter entre 10 e 15 dígitos.")
    private String telefone;

    @NotBlank(message = "O endereço é obrigatório.")
    @Size(min = 5, max = 100, message = "O endereço deve ter entre 5 e 100 caracteres.")
    private String endereco;

    @NotBlank(message = "O login é obrigatório.")
    @Size(min = 4, max = 20, message = "O login deve ter entre 4 e 20 caracteres.")
    private String login;

    @NotBlank(message = "A senha é obrigatória.")
    @Size(min = 6, max = 20, message = "A senha deve ter entre 6 e 20 caracteres.")
    private String senha;
}
