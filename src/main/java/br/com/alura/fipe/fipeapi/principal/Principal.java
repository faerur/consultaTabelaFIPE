package br.com.alura.fipe.fipeapi.principal;

import java.util.Scanner;

import br.com.alura.fipe.fipeapi.consome.ConsultarVeiculo;

public class Principal {
	private ConsultarVeiculo consultar = new ConsultarVeiculo();
	
	public void consultarFipe() {
		consultar.escolheVeiculo();
		consultar.consultarModelo();
		consultar.consultarVeiculo();
	}
	
}
