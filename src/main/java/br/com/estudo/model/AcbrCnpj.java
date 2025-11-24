package br.com.estudo.model;

//PUBLIC E PRIVATE = MODIFICADORES DE ACESSO
//STATIC = MEMBRO DE CLASSE
//VOID = METODO Q NAO RETORNA VALOR
public class AcbrCnpj {
	
	//VARIAVEIS = API (JSON)
	private String cnpj ;
	private String razao_social;
	private String nome_fantasia;
	
	//OBJETO DENTRO DE OBJETO = INNER CLASS
	private NaturezaJuridica natureza_juridica;
	
	//GETTER E SETTERS = METODOS P/ ACESSSAR E MODIFICAR ATRIBUTOS DE FORMA CONTROLADA
	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getRazao_social() {
		return razao_social;
	}

	public void setRazao_social(String razao_social) {
		this.razao_social = razao_social;
	}

	public String getNome_fantasia() {
		return nome_fantasia;
	}

	public void setNome_fantasia(String nome_fantasia) {
		this.nome_fantasia = nome_fantasia;
	}

	public NaturezaJuridica getNatureza_juridica() {
		return natureza_juridica;
	}

	public void setNatureza_juridica(NaturezaJuridica natureza_juridica) {
		this.natureza_juridica = natureza_juridica;
	}
	
	//INNER CLASS NATUREZA JURIDICA
	public static class NaturezaJuridica {
		private String codigo;
		private String descricao;
		
		public String getDescricao() {
			return descricao;			
		}
		
		public void setDescricao(String descricao) {
			this.descricao = descricao;}
		
		//ToString ESPECIFICA PARA ESSA PARTE INTERNA (METODO PRINT P/ O CONSOLE)
		@Override
		public String toString () {
			return codigo + " - " + descricao;
		}
	}
	
	//ToString OBJETO PRINCIPAL (METODO PRINT P/ O CONSOLE)
	@Override
	public String toString() {
		//ERRO N/A = NATUREZA JURIDICA VAZIA
		String natJuridicaTexto = (natureza_juridica != null) ? natureza_juridica.getDescricao() : "N/A";
		
		return "Dados da Empresa\n" + "CNPJ: " + cnpj + "\n" + "Razão Social: " + razao_social + "\n" + "Natureza Jurídica: " + natJuridicaTexto;
		
	}
			
}

