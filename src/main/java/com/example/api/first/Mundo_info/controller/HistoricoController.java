package com.example.api.first.Mundo_info.controller;

import com.example.api.first.Mundo_info.dto.pais.PaisDto;
import com.example.api.first.Mundo_info.entity.HistoricoEntity;
import com.example.api.first.Mundo_info.service.HistoricoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/paises")
@RequiredArgsConstructor
public class HistoricoController {

    private final HistoricoService historicoService;


    @GetMapping("/usuarios/{usuarioId}/pesquisa")
    public ResponseEntity<PaisDto> buscarPaisPorNomeESalvarHistoricoUsuario(@PathVariable("usuarioId") UUID usuarioId, @RequestParam("nome") String nomePais) {
        PaisDto pais = historicoService.buscarPaisPorNomeESalvarHistoricoUsuario(nomePais, usuarioId);
        return ResponseEntity.ok(pais);
    }

    @GetMapping("/usuarios/{usuarioId}/historico")
    public ResponseEntity<List<HistoricoEntity>> listarHistoricoUsuario(@PathVariable("usuarioId") UUID id) {
        var historicoUsuario = historicoService.buscarHistoricoPorUsuario(id);
        return ResponseEntity.ok(historicoUsuario);
    }


}

