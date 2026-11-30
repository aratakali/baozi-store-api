# Baozi Store API
API REST para clientes, produtos e pedidos em Java 17, Spring Boot, Spring Data JPA e banco relacional H2 em modo arquivo.

## Executar
Com JDK 17+ e Maven 3.6.3+: `mvn spring-boot:run`. API: http://localhost:8080. Importe a coleção em `postman/Baozi-Store.postman_collection.json`.

## Rotas
Em `/api/clientes`, `/api/produtos` e `/api/pedidos`: POST, GET, GET `/{id}`, PUT `/{id}` e DELETE `/{id}`. Pedido recebe `cliente: {"id":1}`, `produto: {"id":1}` e `quantidade`.

H2 Console: http://localhost:8080/h2-console; JDBC URL `jdbc:h2:file:./data/baozistore`; usuário `sa`; senha vazia. Datas: AAAA-MM-DD.
