package br.com.alura.fipe.fipeapi.consome;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import br.com.alura.fipe.fipeapi.consultar.ConsultarAPIFipe;
import br.com.alura.fipe.fipeapi.dto.ListaModelosDTO;
import br.com.alura.fipe.fipeapi.dto.MarcaDTO;
import br.com.alura.fipe.fipeapi.dto.ModeloAnoDTO;
import br.com.alura.fipe.fipeapi.dto.VeiculoDTO;
import br.com.alura.fipe.fipeapi.mapeador.MapeadorJson;
import br.com.alura.fipe.fipeapi.model.Marca;
import br.com.alura.fipe.fipeapi.model.Modelo;
import br.com.alura.fipe.fipeapi.model.ModeloAno;
import br.com.alura.fipe.fipeapi.model.Veiculo;




public class ConsultarVeiculo {
	private String urlMarcas = "https://parallelum.com.br/fipe/api/v1/";
	private MapeadorJson mapeador = new MapeadorJson(); 
	private List<Marca> marcas = new ArrayList<>();
	private List<Modelo> modelos = new ArrayList<>(); 
	private ConsultarAPIFipe apiFipe = new ConsultarAPIFipe();
	private Scanner scanner = new Scanner(System.in);
	private String tipo;
	private Integer codigoMarca;
	
	
	public void escolheVeiculo() {
		System.out.println("Selecione o tipo de veiculo.\n1 - Para carros\n2 - Para motos\n3 - Caminhões");
		int escolha = scanner.nextInt();
		if(escolha == 1) {
			this.tipo = "carros";
			consultarMarca();
		}
		if(escolha == 2) {
			this.tipo = "motos";
			consultarMarca();
		}
		if(escolha == 3) {
			this.tipo = "caminhões";
			consultarMarca();
		}
	}
	
	public void consultarMarca() {
		String url = "https://parallelum.com.br/fipe/api/v1/" + tipo + "/marcas";
		String json = apiFipe.consultar(url);
		List<MarcaDTO> marcaDTO = mapeador.converteDadosArray(json, MarcaDTO.class);
		
		marcas = marcaDTO.stream().map(Marca::new)
				.sorted(Comparator.comparing(Marca::getCodigo))
				.collect(Collectors.toList());
		
		marcas.stream().forEach(e -> System.out.println("Marca: " + e.getNome() + " Código: " + e.getCodigo() + "\n"));
		
	}
	
	public void consultarModelo() {
		System.out.println("Escolha a marca desejada a partir dos códigos informados: ");
		codigoMarca = scanner.nextInt();
		Marca marcaSelecionada = marcas.stream().filter(e -> e.getCodigo() == codigoMarca).findFirst().orElse(null);
		String url = urlMarcas.concat(tipo).concat("/marcas/") + codigoMarca + "/modelos";
		if(marcaSelecionada == null) {
			throw new RuntimeException("Código de marca inválido");
		}
		
		String json = apiFipe.consultar(url);
		
		ListaModelosDTO listaModelosDTO = mapeador.converteDadosJson(json, ListaModelosDTO.class);
		modelos = listaModelosDTO.modelos();
		modelos.stream().forEach(e -> System.out.println("Código: " + e.getCodigo() + " Nome do Veículo: " + e.getNome() + "\n"));
			
		} 
	
	
	public void consultarVeiculo() {
		System.out.println("Informe o código do modelo que deseja consultar: ");
		scanner.nextLine();
		int codigoModelo = scanner.nextInt();
		List<Veiculo> veiculos = new ArrayList<>();
//		List<Integer> veiculosSelecionados = modelos.stream()
//				.filter(e -> e.getNome().toLowerCase().contains(nomeModelo.toLowerCase()))
//				.map(Modelo::getCodigo).toList();
		
		Modelo modelo = modelos.stream().filter(e -> e.getCodigo().intValue() == codigoModelo).findFirst().orElse(null);
		String jsonAnos = apiFipe.consultar(urlMarcas.concat(tipo).concat("/marcas/") + codigoMarca + "/modelos/" + modelo.getCodigo() + "/anos/");
		List<ModeloAnoDTO> veiculosAnoDTO = mapeador.converteDadosArray(jsonAnos, ModeloAnoDTO.class);
		List<ModeloAno> veiculosAno = veiculosAnoDTO.stream().map(ModeloAno::new).collect(Collectors.toList());

				
		veiculos = veiculosAno.stream().map(e -> mapeador.converteDadosJson(apiFipe.consultar(urlMarcas.concat(tipo).concat("/marcas/") + codigoMarca + "/modelos/" + codigoModelo + "/anos/" + e.getCodigo()), VeiculoDTO.class)).map(Veiculo::new).collect(Collectors.toList());


		
		
		veiculos.stream()
		.forEach(e -> System.out.println(e.getMarca() + " " + e.getModelo() + " ano: " + e.getAno() + " valor: " + e.getValor() + " combustível: " + e.getCombustivel()));
			
	}
		
	
}
