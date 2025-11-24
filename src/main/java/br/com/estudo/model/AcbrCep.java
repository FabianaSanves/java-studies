package br.com.estudo.model;

public class AcbrCep {

    //VARIAVEIS = API (JSON)
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String municipio;
    private String uf;
    
    // METODOS = Getters e Setters    
    public String getCep() {
        return cep;
    }
    public void setCep(String cep) {
        this.cep = cep;
    }
    public String getLogradouro() {
        return logradouro;
    }
    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }
    public String getComplemento() {
        return complemento;
    }
    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }
    public String getBairro() {
        return bairro;
    }
    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
    public String getMunicipio() {
        return municipio;
    }
    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }
    public String getUf() {
        return uf;
    }
    public void setUf(String uf) {
        this.uf = uf;
    }
    
    //METODO PRINT P/ O CONSOLE
    @Override
    public String toString() {
        return "Endereço: " + logradouro + ", " + bairro + " - " + municipio + "/" + uf + " (CEP: " + cep + ")";
    }
}