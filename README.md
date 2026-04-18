# 🥋 Academia BJJ — API REST

Sistema de gerenciamento de atletas e treinos de Jiu-Jitsu desenvolvido com Java e Spring Boot.

## Tecnologias

- Java 25
- Spring Boot 3.5
- Spring Data JPA
- SQLite (banco de dados persistente)
- HTML, CSS e JavaScript (front-end)

## Funcionalidades

- Cadastrar, listar, atualizar e remover atletas
- Registrar presença em treinos por atleta
- Interface web para interação com a API

## Como rodar

### Pré-requisitos

- JDK 17 ou superior instalado
- IntelliJ IDEA (ou outra IDE Java)

### Passos

1. Clone o repositório
```bash
git clone https://github.com/seu-usuario/jiujitsu.git
```

2. Abra a pasta do projeto no IntelliJ

3. Aguarde o Maven baixar as dependências automaticamente

4. Rode a classe `JiujitsuApplication`

5. A API estará disponível em `http://localhost:8080`

### Front-end

Abra o arquivo `frontend/index.html` diretamente no navegador com a API rodando.

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/atletas` | Lista todos os atletas |
| GET | `/atletas/{id}` | Busca atleta por ID |
| POST | `/atletas` | Cadastra um atleta |
| PUT | `/atletas/{id}` | Atualiza um atleta |
| DELETE | `/atletas/{id}` | Remove um atleta |
| POST | `/atletas/{id}/treinos` | Registra presença em treino |

## Exemplo de requisição

### Cadastrar atleta
```json
POST /atletas
{
  "nome": "Gustavo",
  "faixa": "azul",
  "peso": 65,
  "idade": 19
}
```

### Registrar treino
```json
POST /atletas/1/treinos
{
  "data": "17/04/2026",
  "tipo": "sparring",
  "duracaoMinutos": 90
}
```

## Estrutura do projeto

```
jiujitsu/
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── js/
│       ├── api.js
│       ├── render.js
│       └── main.js
└── src/
    └── main/java/com/academia/jiujitsu/
        ├── controller/
        │   └── AtletaController.java
        ├── model/
        │   ├── Atleta.java
        │   └── Treino.java
        ├── repository/
        │   ├── AtletaRepository.java
        │   └── TreinoRepository.java
        ├── CorsConfig.java
        └── JiujitsuApplication.java
```
