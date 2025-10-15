# 📋 Task Manager - Sistema de Gerenciamento de Projetos e Tarefas

## 📖 Sobre o Projeto

Este é um projeto desenvolvido para **praticar e consolidar os conhecimentos aprendidos** em desenvolvimento Spring Boot. O sistema permite o gerenciamento completo de projetos e suas respectivas tarefas, demonstrando a aplicação de diversos conceitos fundamentais do framework Spring.

## 🎓 Conceitos Praticados

Este projeto demonstra a aplicação prática dos seguintes conceitos:

1. **Arquitetura MVC** - Separação clara entre camadas
2. **Injeção de Dependência** - Uso do Spring IoC Container
3. **Annotations Spring** - Uso extensivo de annotations
4. **JPA/Hibernate** - Mapeamento objeto-relacional
5. **RESTful Design** - APIs seguindo padrões REST
6. **Exception Handling** - Tratamento centralizado de exceções
7. **DTO Pattern** - Separação entre entidades e objetos de transferência
8. **Validation** - Validação de dados de entrada
9. **Content Negotiation** - Suporte a múltiplos formatos
10. **Database Relationships** - Relacionamentos entre entidades

## 📊 Modelo de Dados

### Entidade Projeto
- **ID**: Identificador único
- **Nome**: Nome do projeto (máximo 200 caracteres)
- **Descrição**: Descrição detalhada do projeto
- **Data de Início**: Data de início do projeto
- **Data de Fim**: Data de conclusão prevista
- **Status**: Status do projeto (PLANEJADO, EM_ANDAMENTO, CONCLUIDO)
- **Tarefas**: Lista de tarefas associadas ao projeto

### Entidade Tarefa
- **ID**: Identificador único
- **Título**: Título da tarefa (máximo 200 caracteres)
- **Descrição**: Descrição detalhada da tarefa
- **Prioridade**: Nível de prioridade (BAIXA, MEDIA, ALTA)
- **Concluída**: Status de conclusão (boolean)
- **Data de Criação**: Timestamp de criação
- **Prazo**: Data limite para conclusão
- **Projeto**: Referência ao projeto pai

## 🔗 Endpoints da API

### Projetos

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/projetos/novo` | Criar novo projeto |
| GET | `/projetos/{id}` | Buscar projeto por ID |
| GET | `/projetos?status={status}` | Listar projetos por status |
| GET | `/projetos/tarefas/{id}` | Listar tarefas de um projeto |
| PATCH | `/projetos/atualizar?id={id}` | Atualizar projeto (campos específicos) |
| DELETE | `/projetos/excluir?id={id}` | Excluir projeto |

### Tarefas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/tarefas/novo` | Criar nova tarefa |
| GET | `/tarefas/filtro1?prioridade={prioridade}` | Listar tarefas por prioridade |
| GET | `/tarefas/filtro2?concluida={boolean}` | Listar tarefas por status de conclusão |
| PATCH | `/tarefas/atualizar/{id}` | Atualizar tarefa (campos específicos) |
| DELETE | `/tarefas/excluir?id={id}` | Excluir tarefa |

## 📋 Formatos Suportados

A API suporta múltiplos formatos de entrada e saída:
- **JSON** (application/json)
- **XML** (application/xml)
- **YAML** (application/yaml)

## 🛠️ Configuração do Ambiente

### Pré-requisitos
- Java 21 ou superior
- Maven 3.6+
- MySQL 8.0+

### Configuração do Banco de Dados
1. Crie um banco de dados MySQL chamado `task_manager`
2. Configure as credenciais no arquivo `application.yaml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/task_manager?useTimezone=true&serverTimezone=UTC
    username: seu_usuario
    password: sua_senha
```

### Executando o Projeto

1. **Clone o repositório**
```bash
git clone <url-do-repositorio>
cd task.manager.glau12
```

2. **Configure o banco de dados**
- Crie o banco `task_manager` no MySQL
- Atualize as credenciais em `src/main/resources/application.yaml`

3. **Execute o projeto**
```bash
# Usando Maven Wrapper
./mvnw spring-boot:run

# Ou usando Maven
mvn spring-boot:run
```

4. **Acesse a aplicação**
- A aplicação pode ser testada via Postman

## 📁 Estrutura do Projeto

```
src/main/java/task/manager/glau12/
├── Application.java                 # Classe principal
├── config/                         # Configurações
│   ├── JacksonYaml.java
│   └── WebConfig.java
├── controller/                     # Camada de controle
│   ├── ProjetoController.java
│   └── TarefaController.java
├── dto/                           # Data Transfer Objects
│   ├── request/
│   └── response/
├── exception/                     # Tratamento de exceções
│   ├── handler/
│   └── exceptionResponse/
├── mapper/                        # Mapeamento de objetos
├── model/                         # Entidades JPA
│   ├── enums/
│   ├── Projeto.java
│   └── Tarefa.java
├── repository/                    # Camada de dados
│   ├── ProjetoRepository.java
│   └── TarefaRepository.java
├── service/                       # Camada de negócio
│   ├── ProjetoService.java
│   └── TarefaService.java
└── utils/                         # Utilitários
```

## 🧪 Exemplos de Uso

### Criando um Projeto
```bash
curl -X POST http://localhost:8080/projetos/novo \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Sistema de Vendas",
    "descricao": "Desenvolvimento de sistema completo de vendas",
    "dataInicio": "2024-01-15",
    "dataFim": "2024-06-30",
    "status": "PLANEJADO"
  }'
```

### Criando uma Tarefa
```bash
curl -X POST http://localhost:8080/tarefas/novo \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Criar interface de login",
    "descricao": "Desenvolver tela de autenticação de usuários",
    "prioridade": "ALTA",
    "prazo": "2024-02-15",
    "projetoId": 1
  }'
```

## 👨‍💻 Desenvolvido por

**Glaudencio** - Projeto desenvolvido para prática e consolidação de conhecimentos em Spring Boot.
