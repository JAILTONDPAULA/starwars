package br.com.traumfabrik.starwars.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginDTO (
    @NotBlank(message = "Informe o campo E-mail")
    @Email(message = "Informe um e-mail válido")
    String email,
    @NotBlank(message = "Informe o campo Senha")
    String password) {
    
}
