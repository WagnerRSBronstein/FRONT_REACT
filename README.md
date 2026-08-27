# Projeto Integrador — Catálogo de Jogos Digitais

Aplicação desenvolvida em React integrada a uma API REST em Java com Spring Boot, JdbcTemplate e MySQL.

O sistema permite cadastrar, consultar, editar e excluir jogos digitais, armazenando informações como nome, gênero, empresa, plataforma, data de lançamento, descrição e nota do Metacritic.

## Tecnologias utilizadas

### Front-end

- React
- Vite
- JavaScript
- JSX
- CSS Modules
- Fetch API

### Back-end

- Java
- Spring Boot
- Spring Web
- JdbcTemplate
- MySQL Driver
- MySQL

## Funcionalidades

- Cadastro de jogos;
- Listagem dos jogos cadastrados;
- Busca de jogos por nome;
- Edição de jogos;
- Exclusão de jogos;
- Validação dos dados no back-end;
- Validação da nota do Metacritic entre 0 e 100;
- Atualização automática da lista após cadastro, edição ou exclusão.

## Estrutura do projeto

```text
projeto-integrador/
├── cliente/
│   └── projeto-jogos/
│       ├── src/
│       │   ├── componentes/
│       │   ├── App.jsx
│       │   └── main.jsx
│       ├── package.json
│       └── vite.config.js
│
├── api/
│   ├── src/
│   ├── pom.xml
│   └── script.sql
│
└── README.md
```

A estrutura pode variar caso o front-end e o back-end estejam em repositórios separados.

## Banco de dados

O projeto utiliza um banco MySQL chamado `Projeto`.

A tabela principal é `jogos`.

```sql
CREATE DATABASE Projeto;

USE Projeto;

CREATE TABLE jogos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(500) NOT NULL,
    genero VARCHAR(500) NOT NULL,
    empresa VARCHAR(500) NOT NULL,
    plataforma VARCHAR(500) NOT NULL,
    data_lancamento DATE NOT NULL,
    descricao VARCHAR(500),
    nota_metacritic INT
);
```

Salve esse script também em um arquivo chamado:

```text
script.sql
```

## Configuração do back-end

No arquivo:

```text
src/main/resources/application.properties
```

configure a conexão com o MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/Projeto
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

Caso o usuário `root` possua senha, informe-a em `spring.datasource.password`.

## Como iniciar o MySQL via ZIP

Abra o PowerShell e execute:

```powershell
cd C:\3-sem\Teste\mysql-26.7.0-winx64\mysql-26.7.0-winx64\bin
.\mysqld.exe --console
```

Mantenha essa janela aberta.

Em outra janela, acesse o banco:

```powershell
cd C:\3-sem\Teste\mysql-26.7.0-winx64\mysql-26.7.0-winx64\bin
.\mysql.exe -u root -p
```

Como o usuário `root` está sem senha, pressione Enter quando a senha for solicitada.

## Como executar a API

Abra o projeto da API no IntelliJ IDEA e execute a classe principal da aplicação Spring Boot.

A API será executada, por padrão, em:

```text
http://localhost:8080
```

## Como executar o cliente React

Entre na pasta do front-end:

```bash
cd projeto-jogos
```

Instale as dependências:

```bash
npm install
```

Execute o projeto:

```bash
npm run dev
```

O front-end será disponibilizado, normalmente, em:

```text
http://localhost:5173
```

## Endpoints da API

URL base:

```text
http://localhost:8080/jogos
```

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/jogos` | Lista todos os jogos |
| POST | `/jogos` | Cadastra um jogo |
| GET | `/jogos/nome/{nome}` | Busca jogos pelo nome |
| PUT | `/jogos/id/{id}` | Atualiza um jogo |
| DELETE | `/jogos/id/{id}` | Exclui um jogo |

## Exemplo de cadastro

### Requisição

```http
POST http://localhost:8080/jogos
Content-Type: application/json
```

```json
{
  "nome": "Minecraft",
  "genero": "Sandbox",
  "empresa": "Mojang",
  "plataforma": "PC",
  "dataLancamento": "2011-11-18",
  "descricao": "Jogo de construção e exploração",
  "notaMetacritic": 93
}
```

### Respostas esperadas

Cadastro realizado:

```text
201 Created
```

Dados inválidos:

```text
400 Bad Request
```

## Exemplo de consulta

```http
GET http://localhost:8080/jogos
```

Resposta:

```json
[
  {
    "id": 1,
    "nome": "Minecraft",
    "genero": "Sandbox",
    "empresa": "Mojang",
    "plataforma": "PC",
    "dataLancamento": "2011-11-18",
    "descricao": "Jogo de construção e exploração",
    "notaMetacritic": 93
  }
]
```

## Exemplo de atualização

```http
PUT http://localhost:8080/jogos/id/1
Content-Type: application/json
```

```json
{
  "nome": "Minecraft atualizado",
  "genero": "Sandbox",
  "empresa": "Mojang",
  "plataforma": "PC",
  "dataLancamento": "2011-11-18",
  "descricao": "Descrição atualizada",
  "notaMetacritic": 95
}
```

## Exemplo de exclusão

```http
DELETE http://localhost:8080/jogos/id/1
```

## Integração entre cliente e API

O React realiza requisições para a API utilizando a Fetch API.

- O formulário utiliza `POST` para cadastrar;
- A lista utiliza `GET` para consultar;
- A edição utiliza `PUT`;
- A exclusão utiliza `DELETE`.

Como o front-end e a API utilizam portas diferentes, o back-end permite requisições do front-end por meio de CORS:

```java
@CrossOrigin(origins = "http://localhost:5173")
```

## Observação

A nota do Metacritic é informada no formulário e armazenada junto aos dados do jogo. A aplicação não utiliza dados simulados como fonte principal: os jogos exibidos são obtidos da API e persistidos no MySQL.

## Autores

Projeto desenvolvido para o Projeto Integrador entre as disciplinas de Front-end e Programação Web.
