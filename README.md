# CQRS & Event Sourcing E-Commerce Demo

Aplicação de demonstração de arquitetura **CQRS (Command Query Responsibility Segregation)** e **Event Sourcing** desenvolvida com **Spring Boot**, **Axon Framework**, **Java 17** e **Kotlin**.

O sistema simula o fluxo de catálogo de produtos e criação de pedidos de um e-commerce, separando o modelo de escrita (*Write Model* / Agregados) do modelo de leitura (*Read Model* / Projeções) por meio de comandos, eventos e consultas assíncronas.

---

## Tecnologias Utilizadas

* **Linguagens:** Java 17 & Kotlin 2.1.20 (interoperabilidade via Maven)
* **Framework Backend:** Spring Boot 3.4.4 (Web, Data JPA, Thymeleaf)
* **CQRS & Event Sourcing:** Axon Framework 4.13.1 & Axon Server
* **Banco de Dados:** H2 Database (em memória)
* **Frontend:** Thymeleaf, Bootstrap 5.3.3 e jQuery 3.7.1 (via WebJars)
* **Utilitários:** Lombok 1.18.38 & Maven Wrapper (`mvnw`)

---

## Arquitetura do Projeto

### Diagrama de Componentes e Fluxo (CQRS & Event Sourcing)

```mermaid
flowchart LR
    Client["Client (UI / REST API)"]

    subgraph WriteSide["«package» Command Side (Write Model)"]
        CmdGw["«component»\nCommandGateway"]
        OrderAgg["«aggregate»\nOrder"]
        ProductAgg["«aggregate»\nProduct"]
    end

    EventStore[("«infrastructure»\nAxon Server / Event Store")]

    subgraph ReadSide["«package» Query Side (Read Model)"]
        OrderProj["«eventHandler»\nOrderProjector"]
        ProductProj["«eventHandler»\nProductProjector"]
        H2DB[("«database»\nH2 Read Model\n(OrderSummary / ProductSummary)")]
        QueryGw["«component»\nQueryGateway"]
    end

    Client -->|"POST /CreateOrder\nPOST /addProduct"| CmdGw
    CmdGw -.->|"CreateOrderCommand"| OrderAgg
    CmdGw -.->|"AddProductCommand"| ProductAgg

    OrderAgg -->|"OrderCreatedEvent"| EventStore
    ProductAgg -->|"ProductAddedEvent"| EventStore

    EventStore -->|"OrderCreatedEvent"| OrderProj
    EventStore -->|"ProductAddedEvent\nStockUpdatedEvent"| ProductProj
    OrderProj -.->|"StockUpdatedEvent"| EventStore

    OrderProj -->|"save()"| H2DB
    ProductProj -->|"save()"| H2DB

    Client -->|"GET /orders\nGET /products"| QueryGw
    QueryGw -.->|"GetOrdensQuery\nGetProductsQuery"| H2DB
