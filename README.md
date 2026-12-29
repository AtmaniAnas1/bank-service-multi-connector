# TP : service web multi-connecteurs (REST, GraphQL, SOAP, gRPC)

**Réalisé par : Atmani Anas, classe 5DDSI3**, EMSI Rabat, module Architecture des composants d'entreprise

## [Lire le rapport](Rapport_TP_Atmani_Anas_5DDSI3.ipynb)

Un micro-service bancaire Spring Boot dont la couche métier est exposée par quatre API.

```mermaid
flowchart TB
    G[GraphQL<br/>/graphql] --> S
    R[REST<br/>/api/rest] --> S
    W[SOAP<br/>/api/soap/BankService] --> S
    P[gRPC<br/>port 4444] --> S
    S[Couche service] --> D[Spring Data JPA] --> H[(H2)]
```

## Lancer le projet

Prérequis : JDK 17 et Maven (inclus dans IntelliJ IDEA).

1. Ouvrir le dossier dans IntelliJ IDEA.
2. Lancer `mvn clean install`, qui génère aussi le stub gRPC à partir de `bank.proto`.
3. Exécuter `BankServiceApplication`.

| Interface | URL |
|---|---|
| Console H2 | http://localhost:8080/h2 |
| GraphiQL | http://localhost:8080/graphiql?path=/graphql |
| Swagger UI | http://localhost:8080/api/rest/docs-ui |
| OpenAPI (Postman) | http://localhost:8080/api/rest/docs |
| WSDL (SoapUI) | http://localhost:8080/api/soap/BankService?wsdl |
| gRPC | `localhost:4444` avec `src/main/resources/bank.proto` |

Projet de départ : [bank-service-graphql](https://github.com/abbouformations/bank-service-graphql)
