package com.example.api.first.Mundo_info.client;

import com.example.api.first.Mundo_info.dto.pais.PaisDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "restcoutrizinhas",
        url = "https://restcountries.com/v3.1"
)
public interface RestCountriesClient {

    @GetMapping("/translation/{nomePais}")
    List<PaisDto> buscarPaisPorNome(@PathVariable("nomePais") String nomePais );

    @GetMapping("/alpha/{codigo}")
    List<PaisDto> buscaPaisPorCodigo(@PathVariable("codigo") String codigoPais);


}
