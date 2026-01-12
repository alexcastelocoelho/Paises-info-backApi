package com.example.api.first.Mundo_info.dto.pais;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PaisDto {

    private NomePaisDto name;
    private String cca2;
    private List<String> capital;
    private String region;
    private Double area;

}
