# Sistema de Pedidos

## 📌 Visão Geral

O Sistema de Pedidos é uma API REST desenvolvida com Java e Spring Boot para gerenciar clientes, produtos e pedidos.

O projeto simula o funcionamento de um sistema de vendas, permitindo criar pedidos, controlar estoque, atualizar o status dos pedidos e cancelar pedidos com devolução automática dos produtos ao estoque.

O principal objetivo do projeto foi praticar regras de negócio utilizando Spring Boot, JPA e MySQL.

---

# 👨‍💻 Autor

Desenvolvido por **Leandro Gustavo Graci Eusébio** durante os estudos de Java e Spring Boot.


# 🚀 Tecnologias Utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Insomnia (testes da API)

---

# 📂 Estrutura do Projeto

```
src
 ├── controller
 ├── dto
 ├── model
 ├── repository
 ├── service
 └── SistemaPedidosApplication
```

---

# ✨ Funcionalidades

## Clientes

* Cadastrar cliente
* Listar clientes
* Buscar cliente por ID
* Deletar cliente por ID

## Produtos

* Cadastrar produto
* Listar produtos
* Buscar produto por ID
* Deletar produto por ID

## Pedidos

* Criar pedido
* Listar pedidos
* Buscar pedido por ID
* Atualizar status do pedido
* Cancelar pedido
* Atualizar estoque automaticamente

---

# 📋 Regras de Negócio

## Criação do Pedido

* O cliente deve existir.
* O produto deve existir.
* O pedido deve possuir pelo menos um item.
* A quantidade deve ser maior que zero.
* O estoque deve ser suficiente.
* O valor total do pedido é calculado automaticamente.
* O subtotal de cada item é calculado automaticamente.
* O estoque é reduzido conforme a quantidade comprada.
* Todo pedido é criado com status **PENDENTE**.

---

## Atualização de Status

Fluxo permitido:

```
PENDENTE
   │
   ├──► PAGO
   │        │
   │        ├──► ENVIADO
   │        │         │
   │        │         └──► ENTREGUE
   │
   └──► CANCELADO
```

Regras:

* PENDENTE → PAGO ou CANCELADO
* PAGO → ENVIADO ou CANCELADO
* ENVIADO → ENTREGUE
* ENTREGUE → não pode ser alterado
* CANCELADO → não pode ser alterado

---

## Cancelamento

Ao cancelar um pedido:

* O status é alterado para CANCELADO.
* Todos os produtos retornam ao estoque.
* Apenas pedidos PENDENTE e PAGO podem ser cancelados.

---

# 🔗 Endpoints

## Cliente

| Método | Endpoint       |
| ------ | -------------- |
| POST   | /clientes      |
| GET    | /clientes      |
| GET    | /clientes/{id} |

---

## Produto

| Método | Endpoint       |
| ------ | -------------- |
| POST   | /produtos      |
| GET    | /produtos      |
| GET    | /produtos/{id} |

---

## Pedido

| Método | Endpoint               |
| ------ | ---------------------- |
| POST   | /pedidos               |
| GET    | /pedidos               |
| GET    | /pedidos/{id}          |
| PATCH  | /pedidos/{id}/status   |
| PATCH  | /pedidos/{id}/cancelar |

---

# 📚 Conceitos Praticados

* API REST
* Arquitetura em camadas
* DTOs
* Services
* Controllers
* Repositories
* Spring Data JPA
* Relacionamentos entre entidades
* OneToMany
* ManyToOne
* Enum
* Validações
* Regras de negócio
* Controle de estoque
* Atualização parcial com PATCH
* Conversão de entidades para DTO

---

# ▶️ Como Executar

1. Clone o repositório.

```
git clone <URL_DO_REPOSITORIO>
```

2. Configure o MySQL.

3. Crie um banco chamado:

```
sistema_pedidos
```

4. Configure o `application.properties` com usuário e senha do MySQL.

5. Execute a aplicação.

6. Utilize o Insomnia para consumir os endpoints.

---

# 🎯 Objetivo do Projeto

Este projeto foi desenvolvido com o objetivo de praticar a construção de APIs REST utilizando Spring Boot, aplicando conceitos de modelagem de banco de dados, relacionamentos entre entidades, DTOs, validações, regras de negócio, controle de estoque e gerenciamento do ciclo de vida de pedidos.

---

