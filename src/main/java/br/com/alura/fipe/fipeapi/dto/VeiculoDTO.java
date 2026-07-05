package br.com.alura.fipe.fipeapi.dto;


import com.fasterxml.jackson.annotation.JsonAlias;

public record VeiculoDTO(@JsonAlias("Marca") String marca, 
		@JsonAlias("Modelo") String modelo, 
		@JsonAlias("AnoModelo")Integer ano, 
		@JsonAlias("Valor") String valor, 
		@JsonAlias("Combustivel") String combustivel) {

}
