package com.example.api.first.Mundo_info.service;

import com.example.api.first.Mundo_info.client.RestCountriesClient;
import com.example.api.first.Mundo_info.dto.pais.PaisDto;
import com.example.api.first.Mundo_info.entity.HistoricoEntity;
import com.example.api.first.Mundo_info.entity.UsuarioEntity;
import com.example.api.first.Mundo_info.exception.RecursoNaoEncontradoException;
import com.example.api.first.Mundo_info.repository.HistoricoRepository;
import com.example.api.first.Mundo_info.repository.UsuarioRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HistoricoService {

    private final HistoricoRepository historicoRepository;

    private final UsuarioRepository usuarioRepository;

    private final RestCountriesClient restCountriesClient;

    public PaisDto buscarPaisPorNomeESalvarHistoricoUsuario(String nomePais, UUID usuarioId){
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não localizado"));

        List<PaisDto> paises;

        try {
            paises = restCountriesClient.buscarPaisPorNome(nomePais);
        } catch (FeignException.NotFound exception) {
            throw new RecursoNaoEncontradoException("Pais não localizado");
        }

        PaisDto paisLocalizado = paises.get(0);

        HistoricoEntity historicoSalvar = new HistoricoEntity();
        historicoSalvar.setUsuario(usuario);
        historicoSalvar.setNomePais(paisLocalizado.getName().getCommon());
        historicoSalvar.setCodigoPais(paisLocalizado.getCca2());
        historicoSalvar.setDataVisualizacao(LocalDateTime.now());

        historicoRepository.save(historicoSalvar);

        return paisLocalizado;

    }

    public List<HistoricoEntity> buscarHistoricoPorUsuario(UUID usuarioId) {
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não localizado"));

        return historicoRepository.findByUsuarioId(usuario.getId());
    }



}
