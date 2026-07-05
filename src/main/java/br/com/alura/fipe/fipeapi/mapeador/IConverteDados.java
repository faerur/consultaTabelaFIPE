package br.com.alura.fipe.fipeapi.mapeador;

import java.util.List;

public interface IConverteDados{
	<T> List<T> converteDadosArray(String json, Class<T> classe);
	<T> T converteDadosJson(String json, Class<T> classe);
}
