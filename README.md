# Sistema de Vendas com JDBC

Este é um projeto de estudo em Java focado na construção de uma camada de acesso a dados (DAO) utilizando **JDBC** para realizar operações diretas no banco de dados **PostgreSQL**. O projeto faz parte do Módulo 29 do curso de Backend Java (Projeto 3).

O objetivo principal deste projeto é implementar as operações completas de **CRUD** (Cadastrar, Consultar/Buscar, Atualizar, Excluir e Buscar Todos) para as entidades de `Cliente` e `Produto`.

## 🚀 Tecnologias Utilizadas

- **Java** (JDK 17+)
- **JDBC** (Java Database Connectivity) para comunicação com o banco de dados
- **PostgreSQL** como Banco de Dados Relacional
- **JUnit** para Testes Unitários e de Integração

## ⚙️ Funcionalidades

O sistema possui as seguintes funcionalidades implementadas:
- **Cliente:**
  - `cadastrar(Cliente)`: Insere um novo cliente no banco (com ID gerado via Sequence).
  - `consultar(codigo)`: Busca um cliente pelo seu código único.
  - `atualizar(Cliente)`: Atualiza os dados de um cliente existente.
  - `buscarTodos()`: Retorna uma lista com todos os clientes cadastrados.
  - `excluir(Cliente)`: Remove um cliente do banco de dados.
- **Produto:**
  - `cadastrar(Produto)`: Insere um novo produto (com ID gerado via BigSerial).
  - `consultar(codigo)`: Busca um produto pelo código único.
  - `atualizar(Produto)`: Atualiza os dados (nome, preço) de um produto.
  - `buscarTodos()`: Retorna uma lista de todos os produtos do estoque/banco.
  - `excluir(Produto)`: Exclui um produto baseado no seu código.

## 🗄️ Estrutura do Banco de Dados

Para rodar o projeto localmente, é necessário ter o PostgreSQL instalado e rodar os seguintes scripts para criar o banco de dados `vendas_online_2` e as respectivas tabelas:

```sql
-- Tabela para Cliente (Exemplo com Sequence)
CREATE SEQUENCE SQ_CLIENTE_2 START 1;

CREATE TABLE TB_CLIENTE_2 (
    ID BIGINT DEFAULT nextval('SQ_CLIENTE_2') PRIMARY KEY,
    CODIGO VARCHAR(50) NOT NULL UNIQUE,
    NOME VARCHAR(255) NOT NULL
);

-- Tabela para Produto (Usando BIGSERIAL)
CREATE TABLE TB_PRODUTO (
    ID BIGSERIAL PRIMARY KEY,
    CODIGO VARCHAR(50) NOT NULL UNIQUE,
    NOME VARCHAR(255) NOT NULL,
    PRECO DECIMAL(10,2) NOT NULL
);
```

As credenciais configuradas na `ConnectionFactory` por padrão são:
- URL: `jdbc:postgresql://localhost:5432/vendas_online_2`
- Usuário: `postgres`
- Senha: `0000` (Verifique a senha local da sua máquina e altere em `ConnectionFactory.java` se necessário).

## 🧪 Como Executar os Testes

O projeto foi construído focado em Test Driven Development (TDD) e os testes de integração garantem que toda a comunicação do Java com o JDBC e o PostgreSQL está funcionando corretamente.

Para rodar os testes:
1. Certifique-se de que o PostgreSQL está rodando ativo e a base/tabelas foram criadas.
2. Na sua IDE (Eclipse, IntelliJ, etc) ou via Maven/Gradle, execute as classes como **JUnit Test**:
   - `ClienteTeste.java`
   - `ProdutoTeste.java`
3. Todos os métodos de teste farão fluxos de criar, consultar, listar, atualizar e então deletar os próprios registros de teste do banco, limpando e deixando do jeito que o banco estava antes.

## 📚 Estrutura do Projeto (Pacotes)

- `br.com.eduardo.dao`: Interfaces e Implementações (Data Access Object) do Produto e Cliente.
- `br.com.eduardo.dao.jdbc`: Fábrica de Conexão (ConnectionFactory).
- `br.com.eduardo.domain`: Entidades / Modelos de Negócio (Cliente, Produto).
- `br.com.eduardo`: Diretório raiz dos testes unitários utilizando JUnit.
