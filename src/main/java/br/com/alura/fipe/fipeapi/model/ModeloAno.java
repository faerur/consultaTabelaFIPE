package br.com.alura.fipe.fipeapi.model;

import br.com.alura.fipe.fipeapi.dto.ModeloAnoDTO;

public class ModeloAno {
	private String codigo;
	private String nome;
	
	public ModeloAno(ModeloAnoDTO modeloAno) {
		this.codigo = modeloAno.codigo();
		this.nome = modeloAno.nome();
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNome() {
		return nome;
	}
	
	
	
}
