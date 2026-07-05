package br.com.alura.fipe.fipeapi.model;


import br.com.alura.fipe.fipeapi.dto.MarcaDTO;

public class Marca {
	private Integer codigo;
	private String nome;

	
	public Marca(MarcaDTO dto) {
		this.codigo = dto.codigo();
		this.nome = dto.nome();
	}

	
	
	public int getCodigo() {
		return codigo.intValue();
	}

	public String getNome() {
		return nome;
	}
	
	
}
