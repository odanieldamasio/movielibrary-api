# 🎬 Movie Library API
API simples para gerenciar uma biblioteca de filmes. Trabalho acadêmico da disciplina **Desenvolvimento Web Back-end** no curso de **Análise e Desenvolvimento de Sistemas** da **UNINTER**. Desenvolvido em **Java 17** com **Spring Boot**.

**Nome**: Daniel Damasio

**RU**: 3794071

## 🚀 Como rodar a API

### Pré-requisitos
- [Java 17+](https://adoptium.net/)
- [Maven 3.9+](https://maven.apache.org/)

### Rodando o projeto

Clone o repositório:

```bash
git clone https://github.com/odanieldamasio/movielibrary-api.git
cd movielibrary-api
```

Inicie o Docker:

```bash
docker-compose up -d
```

Compile e rode a aplicação:

```bash
mvn spring-boot:run
```

A API ficará disponível em:

```
http://localhost:8080
```

---

## 📌 Endpoints disponíveis
**title** é obrigatório (não pode ser vazio ou nulo).

**director** é obrigatório (não pode ser vazio ou nulo).

**genre** é obrigatório (não pode ser vazio ou nulo).

**year** deve estar entre 1888 (ano do primeiro filme) e 2100.

### 1. **Listar todos os filmes**
`GET /movies`

**Exemplo:**
```bash
curl -X GET http://localhost:8080/movies
```

---

### 2. **Buscar filme por ID**
`GET /movies/{id}`

**Exemplo:**
```bash
curl -X GET http://localhost:8080/movies/1

```

---

### 3. **Criar um novo filme**
`POST /movies`

**Exemplo:**
```bash
curl -X POST http://localhost:8080/movies \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Interstellar",
    "director": "Christopher Nolan",
    "year": 2014,
    "genre": "Sci-Fi"
  }'
```

---

### 4. **Atualizar um filme**
`PUT /movies/{id}`

**Exemplo:**
```bash
curl -X PUT http://localhost:8080/movies/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Inception (Updated)",
    "director": "Christopher Nolan",
    "year": 2010,
    "genre": "Thriller"
  }'
```

---

### 5. **Deletar um filme**
`DELETE /movies/{id}`

**Exemplo:**
```bash
curl -X DELETE http://localhost:8080/movies/1
```

---

## 🛠 Tecnologias
- Java 17
- Spring Boot 3
- Spring Data JPA
- Maven
- H2 Database

---

## 📄 Licença
Este projeto é open-source sob a licença MIT.
