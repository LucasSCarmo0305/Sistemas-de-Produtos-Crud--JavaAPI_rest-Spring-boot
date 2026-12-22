# Sistema de Produtos (CRUD) - API REST com Spring Boot

API RESTful desenvolvida em Java com Spring Boot e Maven para o gerenciamento de produtos (cadastro, listagem, busca por ID, atualização e remoção), acompanhada de uma interface web estática para testes rápidos no navegador.

## Tecnologias Utilizadas

- Java
- Spring Boot (Spring Web)
- Maven (com Maven Wrapper `mvnw` / `mvnw.cmd`)
- HTML, CSS e JavaScript (interface estática em `src/main/resources/static/index.html`)

## Estrutura do Projeto

```text
Sistemas-de-Produtos-Crud--JavaAPI_rest-Spring-boot-main/
├── .mvn/wrapper/
│   └── maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/br/com/carmo/spring_boot_essentials/
    │   │   ├── SpringBootEssentialsApplication.java
    │   │   ├── controller/
    │   │   │   └── ProdutoController.java
    │   │   ├── database/model/repository/
    │   │   │   └── ProdutoModel.java
    │   │   ├── dto/
    │   │   │   └── ProdutoDto.java
    │   │   ├── exception/
    │   │   │   ├── ErrorResponse.java
    │   │   │   └── NotFoundExcption.java
    │   │   ├── handler/
    │   │   │   └── GlobalExceptionHandler.java
    │   │   └── service/
    │   │       └── ProdutoService.java
    │   └── resources/
    │       ├── application.yaml
    │       └── static/
    │           └── index.html
    └── test/
        └── java/br/com/carmo/spring_boot_essentials/
            └── SpringBootEssentialsApplicationTests.java
```

## Arquitetura em Camadas

- **Controller (`ProdutoController`)**: recebe as requisições HTTP (`GET`, `POST`, `PUT`, `DELETE`), lê parâmetros da URL (`@PathVariable`) e corpo JSON (`@RequestBody`) e delega o processamento para o serviço.
- **Service (`ProdutoService`)**: concentra as regras de negócio e operações de CRUD.
- **DTO (`ProdutoDto`)**: objeto usado para transferência de dados entre cliente e API.
- **Model (`ProdutoModel`)**: representação do produto na camada de dados.
- **Exception e Handler (`NotFoundExcption`, `ErrorResponse`, `GlobalExceptionHandler`)**: tratamento global de exceções para retornar respostas de erro padronizadas.

## Como Executar o Projeto

### Pré-requisitos

- JDK compatível com a versão definida no `pom.xml`
- Git (opcional, para clonar o repositório)

### Passo a passo

1. Clone o repositório ou extraia os arquivos do projeto:
   ```bash
   git clone [https://github.com/SEU-USUARIO/Sistemas-de-Produtos-Crud--JavaAPI_rest-Spring-boot.git](https://github.com/SEU-USUARIO/Sistemas-de-Produtos-Crud--JavaAPI_rest-Spring-boot.git)
   cd Sistemas-de-Produtos-Crud--JavaAPI_rest-Spring-boot
   ```

2. Execute a aplicação usando o Maven Wrapper:

   **Windows (PowerShell / CMD):**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   **Linux / macOS:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. Acesse no navegador (ajuste a porta caso tenha alterado no `application.yaml`):
   ```text
   http://localhost:8080/
   ```

## Comandos Úteis do Maven

- **Executar testes:**
  ```powershell
  .\mvnw.cmd test
  ```
- **Gerar pacote `.jar` (pulando testes):**
  ```powershell
  .\mvnw.cmd clean package -DskipTests
  ```

## Endpoints da API (CRUD)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca um produto pelo ID |
| `POST` | `/produtos` | Cadastra um novo produto |
| `PUT` | `/produtos/{id}` | Atualiza um produto existente pelo ID |
| `DELETE` | `/produtos/{id}` | Remove um produto pelo ID |

*Observação: confirme se o `@RequestMapping` do seu `ProdutoController` utiliza `/produtos` ou outro prefixo.*

### Exemplo de corpo JSON (`POST` / `PUT`)

```json
{
  "nome": "Mouse sem fio",
  "preco": 99.90,
  "quantidade": 15
}
```

## Tratamento de Erros

Quando um produto não é encontrado pelo ID, o serviço lança `NotFoundExcption`, que é interceptada pelo `GlobalExceptionHandler` para devolver uma resposta padronizada via `ErrorResponse`.

## Licença

Projeto desenvolvido para fins de estudo e prática de APIs REST com Spring Boot.
````[cite: 1, 2]
