package br.com.estudo.service;

public class AcbrAuthService {

/* LOGIN/TOKEN
 * HTTPCLIENT P/ NAVEGACAOO
 * GSON P/ TRADUCAO
 */
private final java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
//GSON P/ LER A RESPOSTA DA ACBr
private final com.google.gson.Gson gson = new com.google.gson.Gson();

//GUARDA O ENDEREÇO ONDE É FEITO O LOGIN
private static final String URL_AUTH = "https://auth.acbr.api.br/oauth/token";

//CREDENCIAIS -> SANDBOX
private String clientId = "OE7V2YgpFx8HWNDwZaqG";
private String clientSecret = "kTJSn3nLv4k8vpaUt7JTXtOZHSRUqdnOU3Leh8OS";

/*ESTE METODO DEVOLVE UMA SRRING (TOKEN) / OU ERRO SE FALHAR
 * TRANSFORMA AS CREDENCIAIS DO SANDBOX EM UMA STRING RECONHECIDA PELO SERVIDOR
 * CONFIGURACAO DO HTTPREQUEST = POST (ENVIAR INFORMACOES)
 */
public String realizarLogin() throws java.io.IOException, InterruptedException {
    
    //MONTAGEM DOS DADOS
    String dadosDoFormulario = "grant_type=client_credentials" 
                             + "&scope=cep" 
                             + "&client_id=" + this.clientId 
                             + "&client_secret=" + this.clientSecret;

    //CRIA O PEDIDO (REQUEST)
    java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
            .uri(java.net.URI.create(URL_AUTH)) // ENDEREÇO DE DESTINO 
            .header("Content-Type", "application/x-www-form-urlencoded") //AVISO DE ENVIO DO FORMULARIO
            .POST(java.net.http.HttpRequest.BodyPublishers.ofString(dadosDoFormulario))
            .build();
    
// ENVIO = SYNCRHONOUS
    java.net.http.HttpResponse<String> response = client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());

//VERIFICACAO = CODIGOS(SUCESSO/ERRO)
    //200 OK
    if (response.statusCode() == 200) {
    	String json = response.body();
    	
    //GSON = CONVERTE O TEXTO P/ CLASSE TokenResponse
    br.com.estudo.model.TokenResponse tokenObj = gson.fromJson(json, br.com.estudo.model.TokenResponse.class);
    
    //RETORNA O CODIGO DO TOKEN
    return tokenObj.getAccessToken();
  }
    
    //ERRO (SENHA ERRADA/SERVIDOR FORA DO AR etc)
    System.out.println("Falha no login. Erro: " + response.body());
    return null;
    }
}
            
