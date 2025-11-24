# Integração Java com API ACBr (CEP e CNPJ)

Projeto de estudo desenvolvido para consumir a API REST da ACBr utilizando Java puro e boas práticas de Orientação a Objetos.

## 🚀 Funcionalidades

O sistema é capaz de:
* **Autenticação OAuth2:** Realiza login automático (Client ID/Secret) para obter o Token de acesso.
* **Consulta de CEP:** Busca endereços completos via API.
* **Consulta de CNPJ:** Busca dados cadastrais de empresas (Razão Social, Nome Fantasia e Natureza Jurídica (Código e Descrição)).
* **Tratamento de Erros:** Identifica falhas de conexão, tokens inválidos ou cotas excedidas (401, 403, 404).

## 🛠️ Tecnologias Utilizadas

* **Java 25**
* **Maven** (Gerenciamento de dependências)
* **Gson** (Biblioteca do Google para leitura de JSON)
* **Java HttpClient** (Para requisições HTTP)
* **Eclipse IDE**

## 📂 Estrutura do Projeto

O código foi organizado seguindo o padrão de camadas:
* `model`: Representação dos dados (JSON -> Java).
* `service`: Lógica de conexão e regras de negócio.
* `application`: Interação com o usuário (Console).
