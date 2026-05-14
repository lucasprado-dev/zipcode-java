# 🚀 ZipCode - Localizador de Endereços

Este é um projeto prático desenvolvido durante a especialização em Java. A aplicação permite que o usuário informe um CEP, realize uma consulta em tempo real na API externa **ViaCEP** e salve o resultado formatado em um arquivo JSON local. O projeto foca em boas práticas de Orientação a Objetos e consumo de APIs REST.

## 🛠️ Tecnologias Utilizadas

| Camada           | Tecnologia                 |
| :--------------  |:---------------------------|
| **Linguagem**    | Java 17+                   |
| **JSON Parser**  | Google Gson (v2.10.1)      |
| **HTTP Client**  | Java Native HttpClient     |
| **API Externa**  | ViaCEP (Webservice REST)   |

---

## 📋 Funcionalidades

* **Entrada de Dados:** Recebe o CEP via terminal utilizando a classe `Scanner`.
* **Validação:** Possui uma regra de negócio que valida se o CEP tem 8 dígitos através de uma exceção personalizada (`ErrorZipCode`).
* **Integração com API:** Utiliza o `HttpClient` do Java para realizar requisições HTTP do tipo GET.
* **Manipulação de JSON:** Utiliza a biblioteca **Google Gson** para processar e formatar os dados recebidos.
* **Persistência de Dados:** Salva automaticamente o endereço retornado em um arquivo chamado `Dados.json`.


## 📁 Estrutura do Projeto

O código está organizado seguindo boas práticas de organização por pacotes:

```
zipcode-project/
├── src/
│   └── br/com/alura/zipcode/
│       ├── apiConfig/
│       │   └── ApiConfig.java    # Configurações de endpoint da API
│       ├── data/
│       │   └── ZipCode.java      # Modelo de dados e validações
│       ├── execao/
│       │   └── ErrorZipCode.java # Tratamento de erros customizado
│       └── main/
│           └── Main.java         # Ponto de entrada da aplicação
├── Dados.json                    # Arquivo gerado com o resultado da busca
└── README.md                     # Documentação do projeto
```

## ⚙️ Instalação e Execução

### Pré-requisitos
- Java JDK 11 ou superior.
- Biblioteca Gson (adicionada ao classpath ou via Maven/Gradle).

1. Como rodar:
   Clone o repositório:
   ```
   git clone https://github.com/lucasprado-dev/zipcode-java.git
   ```

2. Configure a dependência (Maven):
   Clone o repositório:
   ```
   XML
   <dependency>
     <groupId>com.google.code.gson</groupId>
     <artifactId>gson</artifactId>
     <version>2.10.1</version>
   </dependency>
   ```

3. Execute a aplicação:

- Rode a classe Main.java. Quando solicitado, insira um CEP (ex: 01001000).

### ⚠️ Regras de Negócio e Exceções

O sistema possui um tratamento rigoroso para garantir a integridade dos dados:

- Causa Raiz: CEPs com comprimento diferente de 8 dígitos.
- Solução: Lançamento da exceção ErrorZipCode, impedindo que uma requisição inválida chegue à API, economizando recursos.

### 📝 Exemplo de Saída (Dados.json)
```
{
"cep": "01001-000",
"logradouro": "Praça da Sé",
"bairro": "Sé",
"localidade": "São Paulo",
"uf": "SP"
}
```

### ⭐ Projeto desenvolvido durante a Especialização Java da Alura.