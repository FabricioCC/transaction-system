# TransactionApp

Sistema de microserviços para processamento de transações, com Kafka e comunicação HTTP entre serviços, rodando em Docker.

---

## Tecnologias

- Java 21 + Spring Boot 3.5  
- Spring Data JDBC + H2 Database  
- Spring Web (REST)  
- Spring Kafka  
- Docker & Docker Compose  

---

## Como Rodar

1. Subir os containers:

```bash
docker-compose up --build
```

2. Acessar os serviços:

TransactionApp: http://localhost:8080

AuthorizerApp: http://localhost:8081

NotificationApp: http://localhost:8082

H2 Console: http://localhost:8080/h2-console (usuário: sa, senha: vazia)