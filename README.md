# Teste - Projeto Full Stack

Projeto full stack com backend em Spring Boot e frontend em Angular.

## 📋 Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- **Java 17** ou superior
- **Maven 3.6+**
- **Node.js 18+** e **npm**
- **Docker** e **Docker Compose**
- **Git**

## 🗂️ Estrutura do Projeto

```
teste/
├── backend/          # API REST com Spring Boot
├── frontend/         # Aplicação Angular
├── docker-compose.yml
└── README.md
```

## 🚀 Como Rodar o Projeto

### 1. Clonar o Repositório

```bash
git clone <url-do-repositorio>
cd teste
```

### 2. Iniciar o Banco de Dados

O projeto utiliza PostgreSQL via Docker. Execute:

```bash
docker-compose up -d
```

Isso irá criar um container PostgreSQL com:
- **Banco**: `teste`
- **Usuário**: `teste`
- **Senha**: `teste`
- **Porta**: `5432`

Para verificar se o container está rodando:

```bash
docker-compose ps
```

### 3. Rodar o Backend

Navegue até a pasta do backend:

```bash
cd backend
```

#### Opção 1: Usando Maven Wrapper (Recomendado)

**Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

#### Opção 2: Usando Maven instalado

```bash
mvn spring-boot:run
```

O backend estará disponível em: **http://localhost:8080**

**Documentação da API (Swagger):** http://localhost:8080/swagger-ui.html

### 4. Rodar o Frontend

Em um novo terminal, navegue até a pasta do frontend:

```bash
cd frontend
```

Instale as dependências:

```bash
npm install
```

Inicie o servidor de desenvolvimento:

```bash
npm start
```

O frontend estará disponível em: **http://localhost:4200**

## 🛠️ Comandos Úteis

### Backend

```bash
# Compilar o projeto
./mvnw clean package

# Executar testes
./mvnw test

# Gerar JAR
./mvnw clean install
```

### Frontend

```bash
# Executar em modo de desenvolvimento
npm start

# Build para produção
npm run build

# Executar testes
npm test

# Verificar sintaxe
ng lint
```

### Docker

```bash
# Iniciar containers
docker-compose up -d

# Parar containers
docker-compose down

# Ver logs
docker-compose logs -f

# Resetar banco de dados (apaga todos os dados!)
docker-compose down -v
docker-compose up -d
```

## 🔧 Configuração

### Backend

As configurações do backend estão em:
- `backend/src/main/resources/application.properties`
- `backend/src/main/resources/application.yml`

### Frontend

As configurações do Angular estão em:
- `frontend/angular.json`
- `frontend/src/environments/`

## 📦 Tecnologias Utilizadas

### Backend
- Java 17
- Spring Boot 3.5.10
- Spring Data JPA
- PostgreSQL
- Lombok
- SpringDoc OpenAPI (Swagger)
- Maven

### Frontend
- Angular 19.2.0
- TypeScript 5.7
- RxJS
- Angular CLI

### Infraestrutura
- Docker & Docker Compose
- PostgreSQL 16

## ❓ Problemas Comuns

### Porta já em uso

Se a porta 8080 (backend), 4200 (frontend) ou 5432 (PostgreSQL) já estiver em uso:

**Backend:** Altere a porta em `backend/src/main/resources/application.properties`:
```properties
server.port=8081
```

**Frontend:** Execute com porta customizada:
```bash
ng serve --port 4201
```

**PostgreSQL:** Altere a porta em `docker-compose.yml`:
```yaml
ports:
  - "5433:5432"
```

### Erro de conexão com o banco

Certifique-se de que:
1. O Docker está rodando
2. O container PostgreSQL está ativo: `docker-compose ps`
3. As credenciais no `application.properties` estão corretas

### Erro no npm install

Tente limpar o cache:
```bash
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

## 📝 Licença

Este projeto é privado e de uso interno.
