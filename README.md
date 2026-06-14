# Task Manager API

API REST para gerenciamento de tarefas, desenvolvida como projeto de portfolio/entrega academica usando Java 17, Spring Boot 3, Maven, PostgreSQL, Spring Data JPA, Bean Validation, Lombok e Swagger/OpenAPI.

## Descricao

A **Task Manager API** permite cadastrar, listar, consultar, atualizar, alterar status e remover tarefas. O projeto segue arquitetura em camadas, separando responsabilidades entre `controller`, `service`, `repository`, `entity`, `dto`, `exception` e `config`.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Bean Validation / Jakarta Validation
- Lombok
- Springdoc OpenAPI / Swagger
- Docker, opcional para deploy

## Estrutura de pacotes

```text
src/main/java/com/lailton/taskmanager
|-- config
|-- controller
|-- dto
|-- entity
|-- exception
|-- repository
`-- service
```

## Funcionalidades

- Criar tarefa
- Listar todas as tarefas
- Filtrar tarefas por status
- Buscar tarefa por ID
- Atualizar completamente uma tarefa
- Atualizar apenas o status da tarefa
- Deletar tarefa
- Validar dados de entrada
- Retornar erros padronizados
- Documentar endpoints com Swagger/OpenAPI

## Modelo de tarefa

### Campos da entidade `Task`

| Campo | Tipo | Obrigatorio | Descricao |
|---|---|---:|---|
| `id` | Long | Sim | Identificador gerado automaticamente |
| `titulo` | String | Sim | Titulo da tarefa |
| `descricao` | String | Nao | Descricao detalhada da tarefa |
| `status` | TaskStatus | Sim | Status atual da tarefa |
| `prioridade` | TaskPriority | Sim | Prioridade da tarefa |
| `dataCriacao` | LocalDateTime | Sim | Data e hora de criacao |
| `dataLimite` | LocalDate | Nao | Data limite para conclusao |

### Status aceitos

```text
PENDENTE
EM_ANDAMENTO
CONCLUIDA
```

### Prioridades aceitas

```text
BAIXA
MEDIA
ALTA
```

## Endpoints

Base URL local:

```text
http://localhost:8080
```

| Metodo | Endpoint | Descricao |
|---|---|---|
| POST | `/tasks` | Cria uma nova tarefa |
| GET | `/tasks` | Lista todas as tarefas |
| GET | `/tasks?status=PENDENTE` | Lista tarefas por status |
| GET | `/tasks/{id}` | Busca uma tarefa pelo ID |
| PUT | `/tasks/{id}` | Atualiza completamente uma tarefa |
| PATCH | `/tasks/{id}/status?status=PENDENTE` | Atualiza apenas o status da tarefa |
| DELETE | `/tasks/{id}` | Remove uma tarefa |

## Exemplos de requisicao

### Criar tarefa

```http
POST /tasks
Content-Type: application/json
```

```json
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Criar uma API REST com Java 17 e PostgreSQL",
  "status": "PENDENTE",
  "prioridade": "ALTA",
  "dataLimite": "2026-06-30"
}
```

### Atualizar tarefa

```http
PUT /tasks/1
Content-Type: application/json
```

```json
{
  "titulo": "Estudar Spring Boot 3",
  "descricao": "Atualizar a tarefa com novas informacoes",
  "status": "EM_ANDAMENTO",
  "prioridade": "MEDIA",
  "dataLimite": "2026-07-05"
}
```

### Atualizar apenas o status

```http
PATCH /tasks/1/status?status=CONCLUIDA
```

## Respostas HTTP

| Codigo | Situacao |
|---:|---|
| 201 | Tarefa criada com sucesso |
| 200 | Consulta ou atualizacao realizada com sucesso |
| 204 | Tarefa removida com sucesso |
| 400 | Erro de validacao ou parametro invalido |
| 404 | Tarefa nao encontrada |
| 500 | Erro interno no servidor |

## Como executar localmente

### 1. Pre-requisitos

Instale:

- Java 17
- PostgreSQL

O projeto inclui Maven Wrapper, entao nao e necessario instalar Maven globalmente.

Opcionalmente, instale:

- Maven 3.6.3 ou superior

### 2. Criar o banco PostgreSQL

Acesse o PostgreSQL e execute:

```sql
CREATE DATABASE task_manager;
```

Usuario e senha padrao para ambiente local:

```text
Usuario: postgres
Senha: postgres
Banco: task_manager
```

Esses valores podem ser alterados por variaveis de ambiente.

### 3. Configurar variaveis de ambiente, opcional

A aplicacao ja possui valores padrao para ambiente local. Caso queira sobrescrever:

#### Windows PowerShell

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/task_manager"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="postgres"
```

#### Linux/macOS

```bash
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/task_manager"
export SPRING_DATASOURCE_USERNAME="postgres"
export SPRING_DATASOURCE_PASSWORD="postgres"
```

### 4. Executar a aplicacao

Na raiz do projeto, execute:

#### Windows

```cmd
mvnw.cmd spring-boot:run
```

#### Linux/macOS

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

A API ficara disponivel em:

```text
http://localhost:8080
```

### 5. Gerar build da aplicacao

#### Windows

```cmd
mvnw.cmd clean package
```

#### Linux/macOS

```bash
./mvnw clean package
```

O arquivo `.jar` sera gerado em:

```text
target/
```

## Swagger/OpenAPI

Apos iniciar a aplicacao, acesse:

```text
http://localhost:8080/swagger-ui.html
```

A especificacao OpenAPI em JSON fica disponivel em:

```text
http://localhost:8080/v3/api-docs
```

## Configuracao do `application.properties`

```properties
server.port=${PORT:8080}

spring.datasource.url=${SPRING_DATASOURCE_URL:jdbc:postgresql://localhost:5432/task_manager}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME:postgres}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD:postgres}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

springdoc.swagger-ui.path=/swagger-ui.html
```

## Deploy no Railway

### 1. Subir o projeto no GitHub

```bash
git init
git add .
git commit -m "Initial commit - Task Manager API"
git branch -M main
git remote add origin URL_DO_SEU_REPOSITORIO
git push -u origin main
```

### 2. Criar projeto no Railway

1. Acesse o Railway.
2. Crie um novo projeto.
3. Selecione **Deploy from GitHub repo**.
4. Escolha o repositorio da API.
5. Adicione um servico PostgreSQL ao projeto.

### 3. Configurar variaveis de ambiente no Railway

Configure as variaveis:

```text
PORT=8080
SPRING_DATASOURCE_URL=jdbc:postgresql://HOST:PORTA/NOME_DO_BANCO
SPRING_DATASOURCE_USERNAME=USUARIO_DO_BANCO
SPRING_DATASOURCE_PASSWORD=SENHA_DO_BANCO
```

No Railway, substitua `HOST`, `PORTA`, `NOME_DO_BANCO`, `USUARIO_DO_BANCO` e `SENHA_DO_BANCO` pelos dados do PostgreSQL criado no proprio Railway.

### 4. Deploy

O Railway devera detectar o projeto Maven/Spring Boot automaticamente. Como alternativa, este projeto tambem possui `Dockerfile` para build e execucao em ambiente Docker.

## Seguranca de senha em producao

O projeto nao fixa credenciais de producao no codigo. Em producao, use sempre variaveis de ambiente:

```text
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
```

## Links do projeto

- Repositorio GitHub: `COLE_AQUI_O_LINK_DO_REPOSITORIO`
- API publicada: `COLE_AQUI_O_LINK_DA_API_NO_RAILWAY`
- Swagger publicado: `COLE_AQUI_O_LINK_DO_SWAGGER`

## Autor

Desenvolvido por **Lailton Costa**.
