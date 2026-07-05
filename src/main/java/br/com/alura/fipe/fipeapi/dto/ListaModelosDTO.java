package br.com.alura.fipe.fipeapi.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAlias;

import br.com.alura.fipe.fipeapi.model.Modelo;

public record ListaModelosDTO(@JsonAlias("modelos") List<Modelo> modelos) {

}
