# Forum Hub - Back-end (Spring Boot)

Projeto pronto para rodar localmente. Implementa:
- Autenticação JWT (Bearer token)
- CRUD de tópicos com regras: apenas usuário autenticado cria; apenas autor edita/exclui.
- H2 em memória para testes
- Dados iniciais em `src/main/resources/data.sql`

## Tecnologias
Java 17, Spring Boot 3, Spring Security, Spring Data JPA, H2, JJWT

## Como rodar
1. Tenha o Java 17 e Maven instalados.
2. No terminal, dentro da pasta do projeto:
```bash
mvn clean package
mvn spring-boot:run
```
3. Acesse a H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:forumdb`, user: `sa`, sem senha)

## Endpoints principais
- `POST /auth/register` — `{ "username": "...", "password": "..." }`
- `POST /auth/login` — retorna `{ "token": "..." }`
- `GET /topicos`
- `GET /topicos/{id}`
- `POST /topicos` — requer header `Authorization: Bearer <token>`
  body: `{ "title":"...", "message":"...", "courseName":"Java" }`
- `PUT /topicos/{id}` — somente autor
- `DELETE /topicos/{id}` — somente autor

## Observações
- A secret em `application.properties` é para desenvolvimento. Troque em produção.
- O `data.sql` inclui um usuário `eric` com senha `password` (bcrypt hashed) e um tópico de exemplo.

