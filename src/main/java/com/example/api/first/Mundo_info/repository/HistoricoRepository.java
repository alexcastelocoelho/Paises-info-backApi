package com.example.api.first.Mundo_info.repository;

import com.example.api.first.Mundo_info.entity.HistoricoEntity;
import com.example.api.first.Mundo_info.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface HistoricoRepository extends JpaRepository<HistoricoEntity, Integer> {
    List<HistoricoEntity> findByUsuarioId(UUID usuarioId);

}
