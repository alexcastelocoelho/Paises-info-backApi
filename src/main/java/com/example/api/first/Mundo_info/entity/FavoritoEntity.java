package com.example.api.first.Mundo_info.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "paises_favoritos_usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FavoritoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonIgnore
    private UsuarioEntity usuario;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String codigoPais;

    @Column(nullable = false)
    private String capital;

    @Column(nullable = false)
    private String regiao;

    @Column(nullable = false)
    private Double area;

    @Column(nullable = false)
    private LocalDateTime favoritadoEm;
}
