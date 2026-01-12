package com.example.api.first.Mundo_info.controller;

import com.example.api.first.Mundo_info.dto.pais.CodigoPaisRequestDto;
import com.example.api.first.Mundo_info.entity.FavoritoEntity;
import com.example.api.first.Mundo_info.service.FavoritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/paises")
@RequiredArgsConstructor
public class FavoritoController {

    private final FavoritoService favoritoService;

    @PostMapping("/usuarios/{usuarioId}/favoritos")
    public ResponseEntity<Void> adicionarPaisFavoritos(@RequestBody CodigoPaisRequestDto codigoPais, @PathVariable("usuarioId") UUID usuarioId) {
        favoritoService.adicionarPaisAosFavoritos(codigoPais, usuarioId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuarios/{usuarioId}/favoritos")
    public ResponseEntity<List<FavoritoEntity>> listarFavoritosDoUsuario(@PathVariable("usuarioId") UUID usuarioId) {
        List<FavoritoEntity> favoritos = favoritoService.listarFavoritosDoUsuario(usuarioId);
        return ResponseEntity.ok(favoritos);
    }

    @DeleteMapping("/usuarios/{usuarioId}/favoritos/{favoritoId}")
    public ResponseEntity<Void> deletarFavoritoUsuario(@PathVariable("usuarioId") UUID usuarioId, @PathVariable("favoritoId") Integer favoritoId) {
        favoritoService.deletarFavoritoUsuario(usuarioId, favoritoId);
        return ResponseEntity.noContent().build();
    }






}
