# Baozi Store API

API REST de uma loja fictícia de pão chinês. O sistema cadastra clientes, produtos e pedidos. Cada pedido vincula um cliente e um produto a uma quantidade.

## Executar

Instale Java 17 ou superior e Maven 3.6.3 ou superior. Na pasta do projeto, execute:

```bash
mvn spring-boot:run
```

A API responde em `http://localhost:8080`. Por padrão usa H2 em memória, que recria os dados quando a aplicação é reiniciada. Para usar MySQL, crie o banco `baozi_store`, configure as variáveis de ambiente `BAOZI_DB_USER` e `BAOZI_DB_PASSWORD` e rode `mvn spring-boot:run -Dspring-boot.run.profiles=mysql`. Use `BAOZI_DB_URL` se precisar de outro endereço JDBC.

## Rotas

| Operação | Clientes | Produtos | Pedidos | Sucesso |
|---|---|---|---|---|
| Criar | POST /clientes | POST /produtos | POST /pedidos | 201 |
| Listar | GET /clientes | GET /produtos | GET /pedidos | 200 |
| Consultar | GET /clientes/{id} | GET /produtos/{id} | GET /pedidos/{id} | 200 |
| Atualizar | PUT /clientes/{id} | PUT /produtos/{id} | PUT /pedidos/{id} | 200 |
| Excluir | DELETE /clientes/{id} | DELETE /produtos/{id} | DELETE /pedidos/{id} | 204 |

`POST` e `PUT` recebem JSON com `Content-Type: application/json`. Exclua o pedido antes do cliente ou produto vinculado. Entradas inválidas retornam 400, registros ausentes retornam 404 e exclusões de clientes ou produtos vinculados retornam 409.

## Testar no Postman

1. Abra o Postman Desktop e selecione **Import**.
2. Importe [Baozi_Store.postman_collection.json](Baozi_Store.postman_collection.json).
3. Com a API em execução, use **Run collection** ou abra as requisições em ordem. Os três POSTs gravam os IDs recebidos automaticamente.
4. Para usar outro nome, altere a variável `nomeCliente` na coleção antes do primeiro POST.

O projeto usa Java, Spring Boot, Spring Data JPA, Hibernate e os pacotes `model`, `repository` e `controller`.
