# 📅 Agenda Semanal

> API REST para organizar a rotina da semana entre vida profissional, espiritual, atividade física e estudos: cadastre compromissos por dia e horário, evite conflitos de agenda e descubra quantas horas por semana você dedica a cada área da vida.

![Status](https://img.shields.io/badge/status-online-brightgreen)
![Java](https://img.shields.io/badge/Java-21-red?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?logo=swagger&logoColor=black)
![Testes](https://img.shields.io/badge/testes-JUnit%205%20%2B%20Mockito-25A162?logo=junit5&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-22-DD0031?logo=angular&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)

## 🌐 Acesse online

| | Link |
|---|---|
| 🖥️ **Aplicação (front-end Angular)** | https://agenda-semanal-web.vercel.app |
| 📖 **Documentação da API (Swagger)** | https://agenda-semanal-szpw.onrender.com/swagger-ui.html |
| 🔗 **Repositório do front-end** | https://github.com/DevPedroBarreto/agenda-semanal-web |

> ⏳ A API está no plano gratuito do Render, que "dorme" após 15 minutos sem uso. A primeira requisição depois disso pode levar cerca de 1 minuto; as seguintes são rápidas.

---

## 💡 Sobre o projeto

A **Agenda Semanal** nasceu de uma necessidade real: organizar a minha rotina e equilibrar quatro áreas da vida.

| Categoria | Valor na API | Exemplos |
|---|---|---|
| 💼 Profissional | `PROFISSIONAL` | trabalho, reuniões, projetos |
| 🙏 Espiritual | `ESPIRITUAL` | igreja, oração, leitura |
| 🏃 Atividade física | `ATIVIDADE_FISICA` | academia, corrida, bicicleta |
| 📚 Estudos | `ESTUDOS` | faculdade, cursos, programação |

Cada compromisso tem um título, um dia da semana, um horário de início e fim e uma categoria:

```
SEGUNDA | 07:00 - 17:00 | Trabalho | PROFISSIONAL
```

O projeto começou como um programa de console em Java puro (veja a tag [`v0.1-console`](https://github.com/DevPedroBarreto/agenda-semanal/tree/v0.1-console)) e evoluiu para uma API REST com Spring Boot, PostgreSQL, documentação interativa e testes automatizados. Hoje ele tem uma interface web em Angular e está publicado na nuvem, com o front-end na Vercel, a API no Render (via Docker) e o banco PostgreSQL no Neon.

## ✨ Funcionalidades

- [x] Cadastrar, listar, buscar, editar e excluir compromissos (CRUD completo)
- [x] Listar a semana ordenada por dia e horário de início
- [x] Filtrar compromissos por dia e por categoria
- [x] Recusar horários inválidos (o fim precisa ser depois do início)
- [x] **Bloquear conflitos de horário** no mesmo dia
- [x] **Resumo semanal de horas por categoria**
- [x] Validação dos dados de entrada com mensagens claras
- [x] Respostas de erro padronizadas em JSON
- [x] Documentação interativa com Swagger
- [x] Testes automatizados das regras de negócio
- [x] Interface web em Angular ([repositório](https://github.com/DevPedroBarreto/agenda-semanal-web))
- [x] Configuração por variáveis de ambiente e CORS configurável
- [x] Deploy online com Docker (Render + Neon + Vercel)

## 🛠️ Tecnologias

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.1 (Spring Web, Validation) |
| Persistência | Spring Data JPA + Hibernate |
| Banco de dados | PostgreSQL |
| Documentação | springdoc-openapi (Swagger UI) |
| Testes | JUnit 5 + Mockito |
| Build | Maven (com Maven Wrapper) |
| Front-end | Angular 22 ([agenda-semanal-web](https://github.com/DevPedroBarreto/agenda-semanal-web)) |
| Deploy | Docker + Render (API), Neon (PostgreSQL), Vercel (front-end) |

## ☁️ Deploy

```
Vercel (Angular)  ──HTTPS──►  Render (Spring Boot em Docker)  ──JDBC/SSL──►  Neon (PostgreSQL)
```

O mesmo código roda no computador e na nuvem: tudo o que muda entre os ambientes vem de **variáveis de ambiente**, com valores padrão para o desenvolvimento local.

| Variável | Para que serve | Padrão local |
|---|---|---|
| `DB_URL` | endereço JDBC do banco | `jdbc:postgresql://localhost:5432/agenda` |
| `DB_USER` | usuário do banco | `postgres` |
| `DB_PASSWORD` | senha do banco | *(sem padrão: obrigatória)* |
| `CORS_ORIGENS` | endereços que podem chamar a API, separados por vírgula | `http://localhost:4200` |
| `PORT` | porta do servidor (definida pelo Render) | `8080` |
| `SHOW_SQL` | exibe o SQL gerado no log | `true` |

O [`Dockerfile`](Dockerfile) usa um build em duas etapas: compila o projeto com o JDK 21 e gera uma imagem final menor, só com o JRE e o `.jar`. Cada `push` na branch `main` dispara um novo deploy automaticamente.

## 🏗️ Arquitetura

O projeto segue a arquitetura em camadas, em que cada uma tem uma única responsabilidade:

```
Cliente (Angular / Swagger / Postman)
        │  HTTP + JSON
        ▼
┌───────────────────────────┐
│  Controller               │  recebe requisições, converte DTOs e devolve o status HTTP
├───────────────────────────┤
│  Service                  │  regras de negócio: horário válido, conflitos, ordenação, resumo
├───────────────────────────┤
│  Repository               │  acesso ao banco via Spring Data JPA
└───────────────────────────┘
        │  SQL (gerado pelo Hibernate)
        ▼
    PostgreSQL

Tratador de erros (@RestControllerAdvice): transforma exceções em respostas JSON padronizadas
```

```
src/main/java/com/pedro/agenda_semanal/
├── AgendaSemanalApplication.java
├── controller/   → CompromissosController
├── service/      → CompromissoService (regras de negócio)
├── repository/   → CompromissoRepository (consultas derivadas do Spring Data)
├── model/        → Compromisso (entidade JPA), Dia, Categoria
├── dto/          → CompromissoRequest (entrada validada), CompromissoResponse (saída)
├── error/        → TratadorDeErros, ErroResponse
└── config/       → CorsConfig (origens permitidas lidas da configuração)
```

A entidade do banco nunca é exposta diretamente: a API recebe e devolve **DTOs**, o que impede, por exemplo, que o cliente escolha o id de um compromisso.

## 🔌 Endpoints

| Método | Endpoint | Descrição | Respostas |
|---|---|---|---|
| `GET` | `/compromissos` | Lista os compromissos, ordenados por dia e início | `200` |
| `GET` | `/compromissos?dia=SEGUNDA` | Filtra por dia | `200` · `400` |
| `GET` | `/compromissos?categoria=ESTUDOS` | Filtra por categoria (os dois filtros podem ser combinados) | `200` · `400` |
| `GET` | `/compromissos/{id}` | Busca um compromisso pelo id | `200` · `404` |
| `GET` | `/compromissos/resumo` | Soma as horas semanais de cada categoria | `200` |
| `POST` | `/compromissos` | Cria um compromisso (o id é gerado pelo banco) | `201` · `400` |
| `PUT` | `/compromissos/{id}` | Substitui um compromisso existente | `200` · `400` · `404` |
| `DELETE` | `/compromissos/{id}` | Remove um compromisso | `204` · `404` |

A documentação completa, com exemplos e a possibilidade de testar cada endpoint pelo navegador, fica no **Swagger**: [online](https://agenda-semanal-szpw.onrender.com/swagger-ui.html) ou, rodando localmente, em `http://localhost:8080/swagger-ui.html`.

### Exemplo: criar um compromisso

**Requisição**

```http
POST /compromissos
Content-Type: application/json

{
  "titulo": "Pedalar",
  "dia": "QUARTA",
  "inicio": "17:40",
  "fim": "18:40",
  "categoria": "ATIVIDADE_FISICA"
}
```

**Resposta** `201 Created`

```json
{
  "id": 16,
  "titulo": "Pedalar",
  "dia": "QUARTA",
  "inicio": "17:40:00",
  "fim": "18:40:00",
  "categoria": "ATIVIDADE_FISICA"
}
```

### Exemplo: resumo de horas

```http
GET /compromissos/resumo
```

```json
{
  "ESTUDOS": 3.25,
  "PROFISSIONAL": 50.0,
  "ESPIRITUAL": 6.5,
  "ATIVIDADE_FISICA": 2.3333333333333335
}
```

### Valores aceitos

| Campo | Valores |
|---|---|
| `titulo` | texto obrigatório, até 100 caracteres |
| `dia` | `SEGUNDA`, `TERCA`, `QUARTA`, `QUINTA`, `SEXTA`, `SABADO`, `DOMINGO` |
| `categoria` | `PROFISSIONAL`, `ESPIRITUAL`, `ATIVIDADE_FISICA`, `ESTUDOS` |
| `inicio`, `fim` | horário no formato `HH:mm` (ex.: `07:00`) |

## 📏 Regras de negócio

- **Horário válido:** o fim precisa ser depois do início.
- **Sem conflitos:** um compromisso não pode se sobrepor a outro do mesmo dia. Compromissos que apenas se encostam (um termina às 18:50 e o outro começa às 18:50) são permitidos.
- **PUT substitui tudo:** envie o compromisso completo, mesmo os campos que não mudaram. As mesmas regras de horário valem na edição, e o próprio compromisso editado não conta como conflito.
- **Filtros sem resultado** respondem `200` com uma lista vazia; o `404` é reservado para um id que não existe.

## ⚠️ Respostas de erro

Todos os erros da API seguem o mesmo formato:

```json
{
  "status": 400,
  "erro": "Conflito de horário com: Faculdade",
  "detalhes": []
}
```

| Situação | `erro` | `detalhes` |
|---|---|---|
| Conflito de horário | `Conflito de horário com: <título>` | vazio |
| Fim antes do início | `O fim precisa ser depois do início` | vazio |
| Campos inválidos ou faltando | `Dados inválidos` | um item por campo, ex.: `titulo: O título é obrigatório` |
| JSON malformado ou valor desconhecido (ex.: `"dia": "segunda"`) | `JSON inválido. Confira os campos e os formatos.` | vazio |

## 🚀 Como executar

### Pré-requisitos

- [Java 21](https://adoptium.net/) (JDK)
- [PostgreSQL](https://www.postgresql.org/download/) rodando na porta padrão `5432`
- Git

O Maven não precisa ser instalado: o projeto inclui o Maven Wrapper (`mvnw`).

### 1. Clonar o repositório

```bash
git clone https://github.com/DevPedroBarreto/agenda-semanal.git
cd agenda-semanal
```

### 2. Criar o banco de dados

No pgAdmin ou no `psql`, crie um banco chamado `agenda`:

```sql
CREATE DATABASE agenda;
```

A tabela `compromissos` é criada automaticamente pelo Hibernate na primeira execução. A aplicação se conecta com o usuário `postgres` em `localhost:5432` (veja `src/main/resources/application.properties`).

### 3. Informar a senha do banco

Por segurança, a senha **não fica no código**: ela é lida da variável de ambiente `DB_PASSWORD`. Defina-a no mesmo terminal em que vai rodar a aplicação.

**Windows (PowerShell)**

```powershell
$env:DB_PASSWORD='sua_senha'
```

**Linux, macOS ou Git Bash**

```bash
export DB_PASSWORD='sua_senha'
```

### 4. Rodar a aplicação

**Windows (PowerShell)**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux, macOS ou Git Bash**

```bash
./mvnw spring-boot:run
```

Quando aparecer `Tomcat started on port 8080`, a API está no ar:

- **Swagger (documentação interativa):** `http://localhost:8080/swagger-ui.html`
- **Especificação OpenAPI (JSON):** `http://localhost:8080/v3/api-docs`

## 🧪 Testes

As regras de negócio do `CompromissoService` são cobertas por testes unitários com **JUnit 5** e **Mockito**. O repositório é substituído por um *mock*, então os testes rodam em segundos e **não precisam de banco de dados**.

| Teste | O que garante |
|---|---|
| `deveCriarCompromissoValido` | um compromisso válido é salvo |
| `deveRecusarFimAntesDoInicio` | horário inválido lança exceção e nada é salvo |
| `deveRecusarConflito` | sobreposição com outro compromisso do dia lança exceção, cita o compromisso em conflito e nada é salvo |

Para rodar:

**Windows (PowerShell)**

```powershell
.\mvnw.cmd test -Dtest=CompromissoServiceTest
```

**Linux, macOS ou Git Bash**

```bash
./mvnw test -Dtest=CompromissoServiceTest
```

## 🧭 Testando com o Postman

Além do Swagger, a pasta [`postman/`](postman/) tem uma Collection com requisições da API. No Postman, clique em **Import** e selecione o arquivo `.json` da pasta.

## 🗺️ Roadmap

- [x] **Etapa 1:** Fundamentos de Java e versão em console ([`v0.1-console`](https://github.com/DevPedroBarreto/agenda-semanal/tree/v0.1-console))
- [x] **Etapa 2:** API REST com Spring Boot (dados em memória)
- [x] **Etapa 3:** Persistência com PostgreSQL, camada service e CRUD completo
- [x] **Etapa 4:** DTOs, validação, regra de conflito, filtros, resumo de horas, tratamento de erros, Swagger e testes
- [x] **Etapa 5:** Front-end em Angular consumindo a API ([agenda-semanal-web](https://github.com/DevPedroBarreto/agenda-semanal-web))
- [x] **Etapa 6:** Deploy da API (Render + Docker), do banco (Neon) e do front-end (Vercel)
- [ ] **Próximos passos:** edição de compromissos pela interface e autenticação de usuários

## 👨‍💻 Autor

**Pedro Barreto**

[![GitHub](https://img.shields.io/badge/GitHub-DevPedroBarreto-181717?logo=github)](https://github.com/DevPedroBarreto)