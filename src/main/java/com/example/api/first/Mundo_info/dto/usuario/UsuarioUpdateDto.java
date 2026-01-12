package com.example.api.first.Mundo_info.dto.usuario;

import jakarta.validation.constraints.*;

public record UsuarioUpdateDto(

        @Size(min = 3, max = 100, message = "Nome precisa ter no minimo 3 caracteres")
        String nome,

        @Min(value = 15, message = "idade minima é 15 anos")
        @Max(value = 110, message = "idade informada invalida")
        Integer idade,

        @Pattern(regexp = "^9\\d{8}$", message = "Informe o 9 junto com seu número")
        String contato,

        @Size(min = 7, message = "Endereço precisa ter no minimo 7 caracteres")
        String endereco

) {
}
