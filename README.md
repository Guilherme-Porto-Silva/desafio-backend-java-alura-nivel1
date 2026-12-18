# 🏢 Reserva de Salas — Checkpoint Desenvolvimento Back-End Java - Nível 1

API REST para gerenciamento de reservas de salas, desenvolvida como projeto prático do **Checkpoint Desenvolvimento Back-End Java - Nível 1** da [Alura](https://www.alura.com.br/).

## 📋 Sobre o Projeto

O sistema permite o cadastro, listagem, atualização e remoção de **salas**, **usuários** e **reservas**, aplicando regras de negócio como validação de capacidade, conflitos de horário e estados de atividade.

### Funcionalidades

- CRUD completo de salas, usuários e reservas
- Validação de conflitos de horário (intervalo semiaberto)
- Controle de estado ativo/inativo para salas, usuários e reservas
- Paginação nas listagens
- Tratamento padronizado de erros HTTP (400, 404, 500)

## 🛠️ Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 25 |
| Spring Boot | 4.2.0 |
| Spring Data JPA | — |
| Spring Web MVC | — |
| Spring Validation | — |
| H2 Database | runtime |
| Maven | — |

## 📁 Estrutura do Projeto

```
src/main/java/Guigui_chan.desafio_backend_java_alura_nivel1/
├── controller/          # Controladores REST (UserController, RoomController, ReservationController)
├── domain/
│   ├── DTO/             # Records de transferência de dados
│   │   ├── user/
│   │   ├── room/
│   │   └── reservation/
│   ├── bank/            # Repositórios JPA (UserBank, RoomBank, ReservationBank)
│   ├── entity/          # Entidades de domínio (User, Room, Reservation)
│   ├── service/         # Serviços de negócio
│   └── validation/      # Interfaces e implementações de validação
└── application.properties
```

## 🚀 Como Rodar

### Pré-requisitos

- [JDK 25](https://openjdk.org/) ou superior
- [Maven](https://maven.apache.org/) (ou use o wrapper `mvnw` incluído)

### Passos

1. Clone o repositório:
   ```bash
   git clone https://github.com/Guilherme-Porto-Silva/desafio-backend-java-alura-nivel1.git
   cd desafio-backend-java-alura-nivel1
   ```

2. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```

3. A API estará disponível em `http://localhost:8080`.

> O projeto usa **H2 em memória** por padrão. O console do H2 fica disponível em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:desafio`).

## 🔌 Endpoints da API

### Usuários — `/usuarios`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/usuarios?id={id}` | Busca usuário por ID |
| `GET` | `/usuarios` | Lista usuários ativos (paginado) |
| `POST` | `/usuarios` | Cadastra novo usuário |
| `PUT` | `/usuarios` | Atualiza usuário existente |
| `DELETE` | `/usuarios?id={id}` | Remove usuário |
| `PUT` | `/usuarios?id={id}` | Alterna estado ativo/inativo |

### Salas — `/salas`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/salas?id={id}` | Busca sala por ID |
| `GET` | `/salas` | Lista salas ativas (paginado) |
| `POST` | `/salas` | Cadastra nova sala |
| `PUT` | `/salas` | Atualiza sala existente |
| `DELETE` | `/salas?id={id}` | Remove sala |
| `PUT` | `/salas?id={id}` | Alterna estado ativo/inativo |

### Reservas — `/reservas`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/reservas?id={id}` | Busca reserva por ID |
| `GET` | `/reservas` | Lista reservas ativas (paginado) |
| `POST` | `/reservas` | Cria nova reserva |
| `PUT` | `/reservas` | Atualiza reserva existente |
| `DELETE` | `/reservas?id={id}` | Remove reserva |
| `PUT` | `/reservas?id={id}` | Alterna estado ativo/inativo |

## 🧪 Testes

Execute os testes de unidade com:

```bash
./mvnw test
```

## 👤 Autor

**Guilherme Porto-Silva** — [GitHub](https://github.com/Guilherme-Porto-Silva)

## 📄 Licença

Este projeto é parte de um desafio educacional da Alura e foi desenvolvido para fins de aprendizado.