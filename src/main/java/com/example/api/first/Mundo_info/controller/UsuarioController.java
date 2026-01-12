package com.example.api.first.Mundo_info.controller;

import com.example.api.first.Mundo_info.dto.PageResponseDto;
import com.example.api.first.Mundo_info.dto.usuario.UsuarioCreateDto;
import com.example.api.first.Mundo_info.dto.usuario.UsuarioDto;
import com.example.api.first.Mundo_info.dto.usuario.UsuarioUpdateDto;
import com.example.api.first.Mundo_info.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> criarUsuario(@RequestBody @Valid UsuarioCreateDto dto) {
        usuarioService.criarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<UsuarioDto>> listarUsuarios(@PageableDefault(page = 0, size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {
        PageResponseDto<UsuarioDto> usuarios = usuarioService.listarUsuarios(pageable);
        return ResponseEntity.ok(usuarios);

    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> listarUmUsuario(@PathVariable("id") UUID id) {
        UsuarioDto usuario = usuarioService.listarUmUsuario(id);
        return ResponseEntity.ok(usuario);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> atualizarUsuario(@PathVariable("id") UUID id,@RequestBody @Valid UsuarioUpdateDto dto){
        usuarioService.atualizarUsuario(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable("id") UUID id) {
        usuarioService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }


}
