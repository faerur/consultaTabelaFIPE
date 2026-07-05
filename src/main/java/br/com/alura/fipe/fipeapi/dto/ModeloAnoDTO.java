package br.com.alura.fipe.fipeapi.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public record ModeloAnoDTO(@JsonAlias("codigo") String codigo, @JsonAlias("nome") String nome) {

}
