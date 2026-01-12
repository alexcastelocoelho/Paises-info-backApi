package com.example.api.first.Mundo_info.repository;

import com.example.api.first.Mundo_info.entity.FavoritoEntity;
import com.example.api.first.Mundo_info.entity.HistoricoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FavoritoRepository extends JpaRepository<FavoritoEntity, Integer> {

}
