package com.example.api.first.Mundo_info.mapstruct.usuario;

import com.example.api.first.Mundo_info.dto.usuario.UsuarioCreateDto;
import com.example.api.first.Mundo_info.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    UsuarioEntity dtoParaUsuarioEntity(UsuarioCreateDto dto);
}
