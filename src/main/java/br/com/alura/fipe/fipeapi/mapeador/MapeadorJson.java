package br.com.alura.fipe.fipeapi.mapeador;

import java.util.List;

import tools.jackson.databind.ObjectMapper;

public class MapeadorJson implements IConverteDados{
	private ObjectMapper mapeador = new ObjectMapper();
	@Override
	public <T> List<T> converteDadosArray(String json, Class<T> classe) {
		return mapeador.readValue(json, mapeador.getTypeFactory()
                .constructCollectionType(List.class, classe));
	}
	@Override
	public <T> T converteDadosJson(String json, Class<T> classe) {
		return mapeador.readValue(json, classe);	}
	
	
}
