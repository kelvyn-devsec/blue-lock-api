# Blue Lock API

API REST para gerenciar jogadores, clubes, managers e campeonatos de futebol. O projeto organiza cada domínio em módulos independentes dentro de uma única aplicação Spring Boot.

## Arquitetura

A aplicação segue uma arquitetura de **monólito modular**, organizada por **Package by Feature**. Cada funcionalidade reúne seus próprios controllers, DTOs, services, repositories e entidades:

```text
dev.kelvyn.bluelockapi
├── championship/
├── club/
├── common/                 # Exceções e tratamento de erros(não aplicado)
├── manager/
└── player/
    ├── enums/
    └── mapper/
```

Os controllers expõem os endpoints REST, os services concentram as regras de negócio, os repositories acessam o banco via Spring Data JPA e os DTOs definem os dados de entrada e saída da API. MapStruct é usado no mapeamento de Player.

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- PostgreSQL
- MapStruct 1.6.3
- Lombok
- Springdoc OpenAPI 2.8.6
- Maven Wrapper

## Regra de cálculo do `overall` do jogador

Ao criar um jogador, o `overall` é calculado como a soma ponderada de sete atributos. Os pesos dependem da posição (`PlayerPosition`) e estão definidos no enum:

```text
overall = shoot × pesoShoot
        + acceleration × pesoAcceleration
        + velocity × pesoVelocity
        + physical × pesoPhysical
        + defence × pesoDefence
        + pass × pesoPass
        + dribble × pesoDribble
```

Os pesos de cada posição somam 1:

| Posição | Shoot | Acceleration | Velocity | Physical | Defence | Pass | Dribble |
|---|---:|---:|---:|---:|---:|---:|---:|
| `CENTER_FORWARD` | 0.30 | 0.12 | 0.13 | 0.18 | 0.03 | 0.10 | 0.14 |
| `SECOND_STRIKER` | 0.23 | 0.15 | 0.15 | 0.10 | 0.04 | 0.16 | 0.17 |
| `FALSE_9` | 0.19 | 0.12 | 0.11 | 0.11 | 0.06 | 0.23 | 0.18 |
| `LEFT_WINGER` | 0.15 | 0.19 | 0.20 | 0.08 | 0.03 | 0.12 | 0.23 |
| `RIGHT_WINGER` | 0.14 | 0.20 | 0.19 | 0.08 | 0.03 | 0.13 | 0.23 |
| `ATTACKING_MIDFIELDER` | 0.18 | 0.13 | 0.12 | 0.09 | 0.06 | 0.24 | 0.18 |
| `CENTRAL_MIDFIELDER` | 0.11 | 0.11 | 0.12 | 0.15 | 0.14 | 0.23 | 0.14 |
| `LEFT_MIDFIELDER` | 0.10 | 0.17 | 0.18 | 0.11 | 0.10 | 0.18 | 0.16 |
| `RIGHT_MIDFIELDER` | 0.10 | 0.18 | 0.17 | 0.11 | 0.10 | 0.19 | 0.15 |
| `DEFENSIVE_MIDFIELDER` | 0.06 | 0.10 | 0.10 | 0.19 | 0.24 | 0.21 | 0.10 |
| `RIGHT_WING_BACK` | 0.08 | 0.19 | 0.20 | 0.14 | 0.15 | 0.13 | 0.11 |
| `LEFT_WING_BACK` | 0.08 | 0.20 | 0.19 | 0.14 | 0.15 | 0.12 | 0.12 |
| `SWEEPER` | 0.03 | 0.13 | 0.14 | 0.16 | 0.28 | 0.19 | 0.07 |
| `RIGHT_BACK` | 0.04 | 0.18 | 0.18 | 0.16 | 0.23 | 0.13 | 0.08 |
| `LEFT_BACK` | 0.04 | 0.18 | 0.17 | 0.17 | 0.23 | 0.13 | 0.08 |
| `CENTER_BACK` | 0.02 | 0.11 | 0.13 | 0.24 | 0.34 | 0.12 | 0.04 |
| `GOALKEEPER` | 0.02 | 0.11 | 0.09 | 0.26 | 0.38 | 0.10 | 0.04 |

O resultado é convertido para inteiro com `intValue()`, portanto a parte decimal é descartada, sem arredondamento. Por exemplo, para `CENTER_FORWARD` com os atributos `80, 75, 78, 70, 30, 65, 82`, o resultado é `74.62`, armazenado como `74`.

## Pré-requisitos

- JDK 25
- PostgreSQL em execução
- Maven (opcional; o projeto inclui o Maven Wrapper)

## Configuração e execução

1. Crie o banco de dados:

   ```sql
   CREATE DATABASE blue_lock_db;
   ```

   Por exemplo, usando `psql`:

   ```bash
   psql -U postgres -h localhost -c "CREATE DATABASE blue_lock_db;"
   ```

2. Configure a conexão para seu PostgreSQL. O arquivo `src/main/resources/application.yaml` usa `localhost:5432/blue_lock_db` e, por padrão, o usuário e a senha `postgres`. Você pode alterar esses valores no arquivo ou defini-los no ambiente:

   ```bash
   export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/blue_lock_db
   export SPRING_DATASOURCE_USERNAME=postgres
   export SPRING_DATASOURCE_PASSWORD=sua_senha
   ```

3. Na raiz do projeto, inicie a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

O Hibernate está configurado com `ddl-auto: update` e `show-sql: true` no YAML atual.

## Swagger / OpenAPI

Com a aplicação em execução, acesse a documentação interativa:

- Swagger UI: <http://localhost:8080/swagger-ui/index.html>
- OpenAPI JSON: <http://localhost:8080/v3/api-docs>

## Endpoints REST

Todos os recursos usam o ID no caminho para consulta, atualização e exclusão.

| Recurso | Método | Endpoint | Operação |
|---|---|---|---|
| Championship | `GET` | `/championship/{id}` | Buscar campeonato |
| Championship | `POST` | `/championship` | Criar campeonato |
| Championship | `PUT` | `/championship/{id}` | Atualizar campeonato |
| Championship | `DELETE` | `/championship/{id}` | Excluir campeonato |
| Club | `GET` | `/club/{id}` | Buscar clube |
| Club | `POST` | `/club` | Criar clube |
| Club | `PUT` | `/club/{id}` | Atualizar clube |
| Club | `DELETE` | `/club/{id}` | Excluir clube |
| Player | `GET` | `/player/{id}` | Buscar jogador |
| Player | `POST` | `/player` | Criar jogador |
| Player | `PUT` | `/player/{id}` | Atualizar jogador |
| Player | `DELETE` | `/player/{id}` | Excluir jogador |
| Manager | `GET` | `/manager/{id}` | Buscar manager |
| Manager | `POST` | `/manager` | Criar manager |
| Manager | `PUT` | `/manager/{id}` | Atualizar manager |
| Manager | `DELETE` | `/manager/{id}` | Excluir manager |

### Exemplo: criar jogador

`POST /player`

```json
{
  "name": "Rin Itoshi",
  "nationality": "JP",
  "age": 17,
  "height": 1.86,
  "playerPosition": "CENTER_FORWARD",
  "salary": 150000.00,
  "retiree": false,
  "shoot": 90,
  "acceleration": 82,
  "velocity": 85,
  "physical": 78,
  "defence": 35,
  "pass": 74,
  "dribble": 88,
  "clubId": 1
}
```

`overall` é calculado pela API a partir da posição e dos atributos enviados; não precisa ser incluído no payload de criação. `clubId` deve identificar um clube existente.
