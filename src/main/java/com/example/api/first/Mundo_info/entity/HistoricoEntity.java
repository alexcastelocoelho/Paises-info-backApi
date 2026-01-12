package com.example.api.first.Mundo_info.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "historico_visualizacao_paises")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HistoricoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String codigoPais;

    @Column(nullable = false)
    private String nomePais;

    @Column(nullable = false)
    private LocalDateTime dataVisualizacao;
}
