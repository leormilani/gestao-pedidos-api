# Gestão de Pedidos API

API REST desenvolvida com **Java 25**, **Spring Boot 4.2.1**, **Spring Data JPA**, **H2 (em memória)**, **DTOs com `record`**, validação com Bean Validation e tratamento global de erros com `@RestControllerAdvice`.

## Endpoints

- `POST /api/pedidos` — Cria um pedido (`201 Created`)
- `GET /api/pedidos` — Lista pedidos (suporta `?status=PENDENTE|CONFIRMADO|...`)
- `GET /api/pedidos/{id}` — Busca pedido por ID (`200 OK` / `404 Not Found`)
- `PUT /api/pedidos/{id}` — Atualiza dados do pedido
- `PATCH /api/pedidos/{id}/status?status=CONFIRMADO` — Atualiza apenas o status
- `DELETE /api/pedidos/{id}` — Remove pedido (`204 No Content` / `404 Not Found`)

## Como executar

```powershell
.\mvnw.cmd spring-boot:run
