package br.com.estudo.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;
import br.com.estudo.model.AcbrCep;


public class AcbrCepService {
	//FERRAMENTAS (CLIENTE HTTP E GSON
	private final HttpClient client = HttpClient.newHttpClient();
	private final Gson gson = new Gson();
	
	// URL DE HOMOLOGACAO = SANDBOX (TESTE)
	private static final String URL_BASE = "https://hom.acbr.api.br/cep/";
	
	//METODO P/ RECEBER O CEP
	public AcbrCep buscarEndereco(String cep, String token) {
		
		try {
			// MONTAR A URL
			String urlCompleta = URL_BASE + cep;
			
			//CRIAR O PEDIDO (REQUEST)
			HttpRequest request = HttpRequest.newBuilder()
					.uri(URI.create(urlCompleta))
					.header("Authorization", "Bearer " + token)
					.header("Content-Type", "application/json")
					.GET()
					.build();
			
			//ENVIO
			System.out.println("Buscando o CEP na URL: " + urlCompleta);
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			
			//VERIFICACAO
			if (response.statusCode() == 200) {
				//SUCESSO
				//CONVERTE TEXTO JSON EM OBJETO JAVA
				String json = response.body();
				return gson.fromJson(json, AcbrCep.class);
			} else {
				//FALHA
				System.out.println("Erro ao buscar CEP. Código: " + response.statusCode());
				System.out.println("Mensagem do Servidor: " + response.body());
				
			}
			
		} catch (Exception e) {
			System.out.println("Erro de conexão: " + e.getMessage());
			e.printStackTrace();
		}
			
					
		return null; // EM FALHAS, RETORNA NULL
	}

}
