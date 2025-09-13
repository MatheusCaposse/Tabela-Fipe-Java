package br.com.fipe.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Carro (@JsonAlias("Marca") String marca,
                    @JsonAlias("Modelo") String modelo,
                    @JsonAlias("Valor") String valor,
                    @JsonAlias("AnoModelo") String ano,
                     @JsonAlias("Combustivel") String combustivel) {


}
