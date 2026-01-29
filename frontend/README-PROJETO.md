# Frontend - Sistema de Pessoas (Angular 19)

Este é o frontend do Sistema de Pessoas, desenvolvido em Angular 19.

## 📋 Funcionalidades Implementadas

### Componentes Criados:

1. **PessoaListComponent** (`/pessoas`)
   - Lista todas as pessoas com paginação
   - Filtros por: nome, CPF, sexo, data de nascimento
   - Ações: visualizar, editar e deletar
   - Navegação entre páginas

2. **PessoaFormComponent** (`/pessoas/novo` e `/pessoas/:id/editar`)
   - Formulário reativo para criar e editar pessoas
   - Validações completas em todos os campos
   - Campos: nome, CPF, data de nascimento, sexo, altura e peso

3. **PessoaDetailComponent** (`/pessoas/:id`)
   - Visualização detalhada de uma pessoa
   - Cálculo de peso ideal
   - Comparação entre peso atual e peso ideal
   - Ações: editar, deletar e voltar

### Serviços:

- **PessoaService**: Comunicação com a API REST
  - `listar(filtro)`: Lista pessoas com filtros e paginação
  - `buscarPorId(id)`: Busca uma pessoa específica
  - `criar(pessoa)`: Cria nova pessoa
  - `editar(id, pessoa)`: Atualiza dados de pessoa
  - `deletar(id)`: Remove pessoa
  - `calcularPesoIdeal(id)`: Calcula peso ideal

### Models/Interfaces:

- `Sexo`: Enum (M/F)
- `Pessoa`: Interface completa da pessoa
- `PessoaCreate`: DTO para criação
- `PessoaFiltro`: Interface para filtros
- `PesoIdeal`: DTO do cálculo de peso ideal
- `Page<T>`: Interface genérica de paginação

## 🚀 Como Executar

### Pré-requisitos:
- Node.js 18+ (recomendado versão LTS)
- npm ou yarn

### Instalação:
```bash
cd frontend
npm install
```

### Desenvolvimento:
```bash
npm start
# ou
ng serve
```

Acesse: `http://localhost:4200`

### Build de Produção:
```bash
npm run build
# ou
ng build
```

## 🔌 Configuração da API

Por padrão, o frontend está configurado para se conectar à API em:
- **URL**: `http://localhost:8080`
- **Endpoint**: `/pessoas`

Para alterar, edite o arquivo: `src/app/services/pessoa.service.ts`

## 🎨 Estrutura do Projeto

```
src/
├── app/
│   ├── components/           # Componentes da aplicação
│   │   ├── pessoa-list/     # Lista de pessoas
│   │   ├── pessoa-form/     # Formulário criar/editar
│   │   └── pessoa-detail/   # Detalhes da pessoa
│   ├── models/              # Interfaces e tipos
│   │   └── pessoa.model.ts
│   ├── services/            # Serviços
│   │   └── pessoa.service.ts
│   ├── app.component.*      # Componente raiz
│   ├── app.routes.ts        # Configuração de rotas
│   └── app.config.ts        # Configuração do app
└── index.html               # Página principal
```

## 📱 Rotas

- `/` - Redireciona para `/pessoas`
- `/pessoas` - Lista de pessoas
- `/pessoas/novo` - Criar nova pessoa
- `/pessoas/:id` - Visualizar detalhes
- `/pessoas/:id/editar` - Editar pessoa

## 🎯 Tecnologias Utilizadas

- **Angular 19** - Framework
- **TypeScript** - Linguagem
- **HttpClient** - Requisições HTTP
- **Reactive Forms** - Formulários reativos
- **Router** - Navegação entre páginas
- **CSS3** - Estilização

## 📝 Notas

- Todos os componentes são standalone (sem NgModule)
- Formulários com validação completa
- Design responsivo
- Interface intuitiva e moderna
