package br.com.estudo.service;

import java.net.URI; 
import java.net.http.HttpClient; 
import java.net.http.HttpRequest; 
import java.net.http.HttpResponse; 
import com.google.gson.Gson; 
import br.com.estudo.model.AcbrCnpj ; 

public class AcbrCnpjService {
	private final HttpClient client = HttpClient.newHttpClient();
	private final Gson gson = new Gson();
	
	// URL DE HOMOLOGACAO = SANDBOX (TESTE)
	private static final String URL_BASE = "https://hom.acbr.api.br/cnpj/";
	
	public AcbrCnpj buscarDadosCnpj (String cnpj, String token) {
		try {
			//MONTAR A URL
			String urlCompleta = URL_BASE + cnpj;
			
			//CRIAR PEDIDO
			HttpRequest request = HttpRequest.newBuilder()
					.uri(URI.create(urlCompleta))
					.header("Authorization", "Bearer " + token)
					.header("Content-Type",  "application/json")
					.GET()
					.build();
			System.out.println("Consultando CNPJ na URL: " + urlCompleta);
			
			//ENVIO
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			
			//VERIFICACAO
			if (response.statusCode() == 200) {
				String json = response.body();
				
				//GSON P/ RESPONDER O ACBRCNPJ E A NATUREZAJURIDICA
				return gson.fromJson(json, AcbrCnpj.class);
			} else {
				System.out.println("Erro na consulta CNPJ. Código: " + response.statusCode());
                System.out.println("Mensagem: " + response.body());				
			}
			
		} catch (Exception e) {
			System.out.println("Erro técnico: " + e.getMessage());
			e.printStackTrace();
		}
		return null;
			
		}
	}


