package com.example.api.first.Mundo_info.repository;

import com.example.api.first.Mundo_info.entity.FavoritoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FavoritoRepository extends JpaRepository<FavoritoEntity, Integer> {
    List<FavoritoEntity> findByUsuarioId(UUID usuarioId);

    boolean existsByUsuarioIdAndCodigoPais(UUID usuarioId,String codigoPais);
}
