package com.example.api.first.Mundo_info.dto.usuario;

import java.time.LocalDate;
import java.util.UUID;

public record UsuarioDto(UUID idUsuario, String nome, Integer idade, LocalDate dataNascimento , String contato, String endereco) {
}
