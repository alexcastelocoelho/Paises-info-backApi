package com.example.api.first.Mundo_info.mapstruct.usuario;

import com.example.api.first.Mundo_info.dto.usuario.UsuarioUpdateDto;
import com.example.api.first.Mundo_info.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UsuarioUpdateMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataNascimento", ignore = true)
    @Mapping(target = "cpf", ignore = true)
    void atualizarUsuario(UsuarioUpdateDto dto, @MappingTarget UsuarioEntity usuario);
}
