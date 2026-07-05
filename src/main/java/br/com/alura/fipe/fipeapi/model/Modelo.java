package br.com.alura.fipe.fipeapi.model;

import com.fasterxml.jackson.annotation.JsonAlias;

import br.com.alura.fipe.fipeapi.dto.ModeloVeiculosDTO;

public class Modelo {
	@JsonAlias("codigo")
	private Integer codigo;
	@JsonAlias("nome")
	private String nome;
	
	public Modelo() {
    }
	
	public Modelo(ModeloVeiculosDTO modelo) {
		this.codigo = modelo.codigo();
		this.nome = modelo.nome();
	}

	public Integer getCodigo() {
		return codigo;
	}


	public String getNome() {
		return nome;
	}




	@Override
	public String toString() {
		return "Codigo: " + codigo + "\nNome: " + nome;
	}
}
