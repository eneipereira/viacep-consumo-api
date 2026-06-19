# ViaCEP Consumo API

Um pequeno projeto em Java, realizado durante o Bootcamp Ser+ Tech da ADA em parceria com a Núclea Associação, utilizando a API pública do [ViaCEP](https://viacep.com.br/) para buscar dados de endereços a partir de um CEP.

## Funcionalidades
- Pesquisa de endereços via CEP formatado ou desformatado (apenas números).
- Validação de quantidade de dígitos do CEP (8 dígitos obrigatórios).
- Tratamento de exceções e loop interativo via console.
- Deserialização do JSON da API direto para objeto Java utilizando `Jackson`.

## Tecnologias e Dependências
- Java 17
- Maven
- [Lombok](https://projectlombok.org/) (redução de boilerplate de código)
- [Jackson Databind](https://github.com/FasterXML/jackson) (Parsing e deserialização de JSON)
- `java.net.http.HttpClient` nativo do Java 11+ para requisições HTTP.

## Como Executar

### Usando o Maven
Na raiz do projeto, execute:
```bash
mvn clean compile
mvn exec:java -D exec.mainClass="com.example.ConsultaCep"
```

Ou, caso tenha empacotado (`mvn clean package`), rode o arquivo `.jar` gerado na pasta `target`.

## Exemplo de Uso
```text
Digite o CEP (ou 'sair' para encerrar): 01001000

=== Informações do CEP ===
CEP: 01001-000
Logradouro: Praça da Sé
Bairro: Sé
Localidade: São Paulo - SP
```
