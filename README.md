# Employee Management API

> Projeto: sistema de gerenciamento de funcionários (Spring Boot 4 + Java 25)

---

## Visão geral

Este repositório contém uma API REST construída com **Spring Boot 4** e **Java 25** para gerenciar funcionários e recursos relacionados (endereços, cargos, etc.). O objetivo é ser um projeto de portfólio com arquitetura limpa, camadas de DTO/Model/Repository/Service/Controller, validações com Jakarta Validation, e persistência com JPA.

> Observação: este README foi gerado automaticamente a partir da análise do repositório. Verifique e ajuste *endpoints*, *nomes de pacotes* e *variáveis de ambiente* conforme necessário.

---

## Tecnologias

- Java 25
- Spring Boot 4 (Spring Web, Spring Data JPA)
- Banco de dados relacional (PostgreSQL recomendado)
- Maven (wrapper incluído: `mvnw` / `mvnw.cmd`)
- Docker & Docker Compose (arquivo `docker-compose.yml` incluído)
- Lombok (redução de boilerplate)
- JPA/Hibernate
- (Recomendado) Flyway ou Liquibase para migrações
- (Opcional) Springdoc / Swagger para documentação OpenAPI

---

## Estrutura do repositório

Durante a análise identifiquei os arquivos/pastas principais a seguir — confirme se correspondem ao seu projeto local:

- `.mvn/` — Maven wrapper
- `pom.xml` — dependências e build do projeto
- `docker-compose.yml` — orquestração (DB + app)
- `src/main/java/...` — código-fonte (pacotes esperados: `com.Okina021.employee_menagement_api`)
    - `models` — entidades JPA (ex.: `Employee`, `Address`)
    - `dtos` — DTOs de resposta/entrada (ex.: `AddressResponseDto`)
    - `enums` — enums como `StateBr`
    - `repositories` — interfaces JPA
    - `services` — lógica de negócio
    - `controllers` — endpoints REST
- `src/main/resources` — `application.yml` / `application.properties` e recursos

> Fonte: visualização do repositório no GitHub (lista de arquivos). citeturn0view0

---

## Requisitos (local)

- Java 25 instalado (ou use Docker)
- Maven (não estritamente necessário se usar `./mvnw`)
- Docker & Docker Compose (se for subir via `docker-compose`)

---

## Variáveis de ambiente e profiles

Crie um arquivo `.env` ou `application-local.yml` com as variáveis necessárias. Exemplo sugerido (ajuste às suas configurações):

```
# Exemplo .env / application.yml properties
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/employee_management
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
SPRING_JPA_HIBERNATE_DDL_AUTO=update
SPRING_PROFILES_ACTIVE=local

# Porta da aplicação
SERVER_PORT=8080
```

No Spring Boot 4 você continua usando perfis (`spring.profiles.active`) — coloque `application.yml` com configurações comuns e `application-local.yml`/`application-prod.yml` para cada perfil.

---

## Rodando localmente

### 1) Com Maven wrapper

```bash
# clonar
git clone https://github.com/Okina021/employee_menagement.git
cd employee_menagement

# build
./mvnw clean package -DskipTests

# rodar
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

### 2) Usando o jar gerado

```bash
java -jar target/*.jar --spring.profiles.active=local
```

### 3) Usando Docker Compose (se o arquivo existir/estiver configurado)

```bash
# sobe containers (por ex. db + app)
docker compose up --build
```

> Confirme no `docker-compose.yml` quais serviços e variáveis estão configuradas (nome do serviço do banco, portas, volumes). A lista de arquivos mostra que existe `docker-compose.yml` no repo. citeturn0view0

---

## Banco de dados

Recomendo usar **PostgreSQL** (configurável via `SPRING_DATASOURCE_*`). Para migrações de schema, adicione **Flyway** ou **Liquibase** ao `pom.xml` para manter versões do schema.

Exemplo (Flyway):

```xml
<!-- Adicionar ao pom.xml -->
<dependency>
  <groupId>org.flywaydb</groupId>
  <artifactId>flyway-core</artifactId>
</dependency>
```

---

## Endpoints (exemplo)

A seguir há um exemplo sugestivo de endpoints REST típicos que um projeto de gerenciamento de funcionários teria. **Verifique os controllers reais no seu código e substitua os caminhos abaixo conforme necessário**.

- `GET /api/employees` — listar funcionários (paginação / filtros)
- `GET /api/employees/{id}` — ver funcionário
- `POST /api/employees` — criar funcionário (request DTO)
- `PUT /api/employees/{id}` — atualizar
- `DELETE /api/employees/{id}` — remover
- `GET /api/employees/{id}/addresses` — endereços do funcionário

Sugestões de payloads e exemplos de `curl` estão incluídos no arquivo `examples/` (recomendo criar essa pasta no repo com Postman/Insomnia export).

---

## Documentação da API

Se ainda não estiver configurado, recomendo adicionar **Springdoc (OpenAPI)** para gerar documentação auto-hospedada (Swagger UI).

Dependência (pom):

```xml
<dependency>
  <groupId>org.springdoc</groupId>
  <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
  <version>2.1.0</version> <!-- ajuste conforme compatibilidade com Spring Boot 4 -->
</dependency>
```

URL padrão: `http://localhost:8080/swagger-ui.html` ou `/swagger-ui/index.html`.

---

## Testes

Inclua testes unitários e de integração. Com Spring Boot 4 + JUnit 5, recomenda-se:

- `@SpringBootTest` para testes de integração
- `@DataJpaTest` para repositórios
- `MockMvc` ou `WebTestClient` para testes de controladores

---

## Observações detectadas no repositório (análise rápida)

A partir da inspeção da árvore do repositório identifiquei estas informações:

- Há suporte ao Maven wrapper (`.mvn` e `mvnw`) — facilita build em CI/PCs sem Maven instalado. citeturn0view0
- Existe `pom.xml` no repositório. Recomendo revisar dependências para confirmar compatibilidade com Java 25 e Spring Boot 4. (arquivo `pom.xml` presente). citeturn3view0
- Código usa padrões comuns: há pacotes `models`, `dtos`, `enums` (ex.: `AddressResponseDto`, `StateBr`) — isso indica uso de DTOs e validações. (Trechos do código aparecem em conversas anteriores e no tree do repo). citeturn0view0turn5view2
- `README.md` atual no repo é curto; por isso criei um README completo (este documento) que você pode ajustar.

---

## Checklist de melhorias (prioridade sugerida)

1. **Documentação**: completar README (este documento), adicionar exemplos de requests, Postman collection e README para o docker-compose.
2. **OpenAPI**: adicionar Springdoc/Swagger para facilitar consumo da API.
3. **Migrations**: adicionar Flyway/Liquibase para versionamento de schema.
4. **Testes**: aumentar cobertura com testes unitários e integração.
5. **CI/CD**: adicionar GitHub Actions para build/test e push de imagens Docker.
6. **Dockerfile**: adicionar Dockerfile otimizado multistage para gerar a imagem da aplicação.
7. **Segurança**: configurar controle de erros padronizado (ControllerAdvice) e validação de entrada.
8. **Exemplos**: criar `examples/` com cURL/Postman, e `docs/` com arquitetura e ERD.

---

## Contribuindo

1. Fork
2. Crie uma branch `feature/descricao`.
3. Commit e push.
4. Abra Pull Request descrevendo o que foi feito.

---

## Licença

Adicione um arquivo `LICENSE` com a licença que desejar (MIT é comum para projetos de portfólio).

---

## Contato

- GitHub: `https://github.com/Okina021/employee_menagement`


---

> Se quiser, eu colo o README diretamente no arquivo `README.md` do seu repositório (faço um patch para você aplicar) ou eu comito via orientações passo-a-passo. Diga qual opção prefere.

