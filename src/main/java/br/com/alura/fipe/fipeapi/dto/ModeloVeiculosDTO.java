package br.com.alura.fipe.fipeapi.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public record ModeloVeiculosDTO(@JsonAlias("codigo") Integer codigo, @JsonAlias("nome") String nome) {

}
