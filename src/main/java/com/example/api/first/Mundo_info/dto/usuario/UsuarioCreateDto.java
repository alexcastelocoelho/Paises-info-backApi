package com.example.api.first.Mundo_info.dto.usuario;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UsuarioCreateDto(

        @NotBlank
        @Size(min = 3, max = 100, message = "Nome precisa ter no minimo 3 caracteres")
        String nome,


        @NotNull(message = "Informe sua idade")
        @Min(value = 15, message = "idade minima é 15 anos")
        @Max(value = 110, message = "idade informada invalida")
        Integer idade,


        @NotBlank(message = "Informe o seu cpf")
        @Size(min = 11, max = 11, message = "Cpf precisa ter 11 caracteres")
        String cpf,


        @NotNull(message = "Informe sua data de nascimento")
        @JsonFormat(pattern = "dd/MM/yyyy")
        @Past(message = "Verifique e confirme sua data de nascimento")
        LocalDate dataNascimento,


        @NotBlank(message = "Informe seu número de contato")
        @Pattern(regexp = "^9\\d{8}$", message = "Informe o 9 junto com seu número")
        String contato,


        @NotBlank(message = "Informe o seu endereço ")
        @Size(min = 7, message = "Endereço precisa ter no minimo 7 caracteres")
        String endereco
) {
}
