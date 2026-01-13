package com.example.api.first.Mundo_info.service;

import com.example.api.first.Mundo_info.client.RestCountriesClient;
import com.example.api.first.Mundo_info.dto.pais.CodigoPaisRequestDto;
import com.example.api.first.Mundo_info.dto.pais.PaisDto;
import com.example.api.first.Mundo_info.entity.FavoritoEntity;
import com.example.api.first.Mundo_info.entity.UsuarioEntity;
import com.example.api.first.Mundo_info.exception.CodigoPaisConflitoException;
import com.example.api.first.Mundo_info.exception.RecursoNaoEncontradoException;
import com.example.api.first.Mundo_info.repository.FavoritoRepository;
import com.example.api.first.Mundo_info.repository.UsuarioRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FavoritoService {

    private final FavoritoRepository favoritoRepository;

    private final UsuarioRepository usuarioRepository;

    private final RestCountriesClient restCountriesClient;

    public void adicionarPaisAosFavoritos(CodigoPaisRequestDto codigoPais, UUID usuarioId){
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não localizado"));

        if (favoritoRepository.existsByUsuarioIdAndCodigoPais(usuario.getId(),codigoPais.codigo())){
            throw new CodigoPaisConflitoException("codigo de pais já registrado para o usuario");
        }

        List<PaisDto> paises;

        try {
            paises = restCountriesClient.buscaPaisPorCodigo(codigoPais.codigo());
        } catch (FeignException.NotFound exception) {
            throw new RecursoNaoEncontradoException("Pais não localizado");
        }

        PaisDto paisLocalizado = paises.get(0);

        FavoritoEntity favoritoSalvar = new FavoritoEntity();
        favoritoSalvar.setUsuario(usuario);
        favoritoSalvar.setNome(paisLocalizado.getName().getCommon());
        favoritoSalvar.setCodigoPais(paisLocalizado.getCca2());
        favoritoSalvar.setCapital(paisLocalizado.getCapital().get(0));
        favoritoSalvar.setRegiao(paisLocalizado.getRegion());
        favoritoSalvar.setArea(paisLocalizado.getArea());
        favoritoSalvar.setFavoritadoEm(LocalDateTime.now());

        favoritoRepository.save(favoritoSalvar);

    }

    public List<FavoritoEntity> listarFavoritosDoUsuario(UUID usuarioId) {
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não encontrado"));
        return favoritoRepository.findByUsuarioId(usuario.getId());

    }

    public void deletarFavoritoUsuario(UUID usuarioId, Integer favoritoId) {
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não encontrado"));

        FavoritoEntity favorito = favoritoRepository.findById(favoritoId).orElseThrow(() -> new RecursoNaoEncontradoException("Pais favorito do usuario não encontrado"));
        favoritoRepository.deleteById(favorito.getId());
    }
}
