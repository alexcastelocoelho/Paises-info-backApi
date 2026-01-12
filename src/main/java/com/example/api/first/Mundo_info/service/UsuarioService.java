package com.example.api.first.Mundo_info.service;

import com.example.api.first.Mundo_info.dto.PageResponseDto;
import com.example.api.first.Mundo_info.dto.usuario.UsuarioCreateDto;
import com.example.api.first.Mundo_info.dto.usuario.UsuarioDto;
import com.example.api.first.Mundo_info.dto.usuario.UsuarioUpdateDto;
import com.example.api.first.Mundo_info.entity.UsuarioEntity;
import com.example.api.first.Mundo_info.exception.CpfConflitoException;
import com.example.api.first.Mundo_info.exception.RecursoNaoEncontradoException;
import com.example.api.first.Mundo_info.mapstruct.usuario.UsuarioMapper;
import com.example.api.first.Mundo_info.mapstruct.usuario.UsuarioUpdateMapper;
import com.example.api.first.Mundo_info.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    private final UsuarioMapper usuarioMapper;

    private  final UsuarioUpdateMapper usuarioUpdateMapper;

    public void criarUsuario(UsuarioCreateDto dto) {
        if (usuarioRepository.existsByCpf(dto.cpf())){
            throw new CpfConflitoException("Cpf registrado no sistema");
        }

        UsuarioEntity usuarioSalvar = usuarioMapper.dtoParaUsuarioEntity(dto);
        usuarioRepository.save(usuarioSalvar);
    }

    public PageResponseDto<UsuarioDto> listarUsuarios(Pageable pageable) {
        Page<UsuarioDto> usuariosDto = usuarioRepository.findAll(pageable)
                .map(usuario -> new UsuarioDto(usuario.getId(), usuario.getNome(), usuario.getIdade(), usuario.getDataNascimento(), usuario.getContato(), usuario.getEndereco()));

        return new PageResponseDto<>(usuariosDto.getContent(), usuariosDto.getNumber(), usuariosDto.getSize(),usuariosDto.getTotalElements(), usuariosDto.getTotalPages(), usuariosDto.isFirst(), usuariosDto.isLast());

    }

    public UsuarioDto listarUmUsuario(UUID id) {
        UsuarioEntity usuario = usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não localizado"));
        return new UsuarioDto(usuario.getId(), usuario.getNome(), usuario.getIdade(), usuario.getDataNascimento(), usuario.getContato(), usuario.getEndereco());
    }

    public void atualizarUsuario(UUID id, UsuarioUpdateDto dto) {
        UsuarioEntity usuarioAtualizar = usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não localizado"));
        usuarioUpdateMapper.atualizarUsuario(dto, usuarioAtualizar);
        usuarioRepository.save(usuarioAtualizar);
    }


    public void deletarUsuario(UUID id) {
        UsuarioEntity usuario = usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não localizado"));
        usuarioRepository.deleteById(usuario.getId());
    }


}
