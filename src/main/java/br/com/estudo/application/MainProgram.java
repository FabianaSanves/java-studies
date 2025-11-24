package br.com.estudo.application;

import java.util.Scanner;
import br.com.estudo.model.AcbrCep;
import br.com.estudo.model.AcbrCnpj; 
import br.com.estudo.service.AcbrAuthService;
import br.com.estudo.service.AcbrCepService;
import br.com.estudo.service.AcbrCnpjService; 


public class MainProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner leitor = new Scanner(System.in);
		
		//SOLICITA AO USUARIO UM CEP		
        System.out.println("Sistema de Consulta Integrado ACBr");
        
        
        try {
        	//AUTENTICACAO
            System.out.println("[1/3] Autenticando credenciais...Aguarde.");
            AcbrAuthService authService = new AcbrAuthService();
            String token = authService.realizarLogin();
            
            if (token == null) {
                System.out.println("Erro. Não foi possível realizar login. Necessário verificar credenciais.");
                return;
            }
            System.out.println("Login realizado com sucesso! Credenciais validadas");

            // 2. MENU DE ESCOLHA
            System.out.println("\nO que você deseja consultar?");
            System.out.println("1 - Consultar CEP");
            System.out.println("2 - Consultar CNPJ");
            System.out.print("Digite a opção: ");
            String opcao = leitor.nextLine();

            if (opcao.equals("1")) {
                //CONSULTA DO CEP
                System.out.print("Por favor, digite um CEP (Atenção! O CEP deve conter apenas números): ");
                String cep = leitor.nextLine();
                
                System.out.println("[2/3] Consultando CEP...");
                AcbrCepService cepService = new AcbrCepService();
                AcbrCep endereco = cepService.buscarEndereco(cep, token);
                
                if (endereco != null) {
                	System.out.println("\nSUCESSO! o CEP encontrado:");
                	System.out.println(endereco);
                } else {
                	System.out.println("CEP não encontrado ou, pode ter ocorrido algum erro na busca, vamos tentar novamente. ");
                }

            } else if (opcao.equals("2")) {
                //CONSULTA CNPJ
                System.out.print("Por favor, digite o CNPJ (Atenção! O CNPJ deve conter apenas números): ");
                String cnpjDigitado = leitor.nextLine();
                
                System.out.println("[3/3] Consultando CNPJ...");
                AcbrCnpjService cnpjService = new AcbrCnpjService();
                AcbrCnpj empresa = cnpjService.buscarDadosCnpj(cnpjDigitado, token);
                
                if (empresa != null) {
                    System.out.println("\nSUCESSO! Dados do CNPJ encontrados:");
                    System.out.println(empresa); //CHAMA O toString
                } else {
                    System.out.println("CNPJ não encontrado ou, pode ter ocorrido algum erro na busca, vamos tentar novamente.");
                }

            } else {
                System.out.println("Opção inválida.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            leitor.close();
        }
    }
}

