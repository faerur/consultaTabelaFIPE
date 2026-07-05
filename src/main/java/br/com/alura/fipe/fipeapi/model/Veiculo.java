package br.com.alura.fipe.fipeapi.model;

import java.math.BigDecimal;


import br.com.alura.fipe.fipeapi.dto.VeiculoDTO;

public class Veiculo {
	private String marca; 
	private String modelo; 
	private Integer ano; 
	private String valor; 
	private String combustivel;
	
	public Veiculo(VeiculoDTO veiculoDTO) {
		this.marca = veiculoDTO.marca();
		this.modelo = veiculoDTO.modelo();
		this.ano = veiculoDTO.ano();
		this.valor = veiculoDTO.valor();
		this.combustivel = veiculoDTO.combustivel();
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	public Integer getAno() {
		return ano;
	}

	public String getValor() {
		return valor;
	}

	public String getCombustivel() {
		return combustivel;
	}
	
	
	
}
