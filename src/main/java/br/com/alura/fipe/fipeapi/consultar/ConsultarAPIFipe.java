package br.com.alura.fipe.fipeapi.consultar;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultarAPIFipe {

	public String consultar(String url) {
		HttpClient client = HttpClient.newBuilder().build();
		HttpRequest request = HttpRequest.newBuilder(URI.create(url)).build();
		try {
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			String json = response.body();
			return json;
		}
		catch (IOException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}
	
	
}
