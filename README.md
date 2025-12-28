Aqui está o arquivo completo em formato `.md`. Basta copiar o conteúdo abaixo e salvar como `README.md`.

```markdown
# Shorten URL Service 🔗

Este é um serviço de encurtamento de URLs desenvolvido com **Java 21** e **Spring Boot**. O projeto utiliza **MongoDB** para persistência de dados e é totalmente "dockerizado" para facilitar o desenvolvimento e implantação.

## 🛠️ Instalação e Execução

### 1. Suba o banco de dados (MongoDB)
O projeto utiliza uma instância oficial do MongoDB via Docker com autenticação habilitada.

```bash
docker-compose up -d

```

### 2. Configure o arquivo application.properties

Certifique-se de que o arquivo em `src/main/resources/application.properties` contém a URI correta para autenticação:

```properties
spring.data.mongodb.uri=mongodb://admin:123@localhost:27017/shortenerdb?authSource=admin

```

### 3. Execute a aplicação

```bash
mvn spring-boot:run

```

---

## 🔌 API Endpoints

### 1. Encurtar URL

**POST** `/shorten`

**Payload:**

```json
{
  "url": "[https://www.google.com](https://www.google.com)"
}

```

**Resposta (200 OK):**

```json
{
  "originalUrl": "[https://www.google.com](https://www.google.com)",
  "shortUrl": "http://localhost:8080/a7B2x"
}

```

### 2. Redirecionar

**GET** `/{id}`

Ao acessar a URL encurtada, o serviço busca a URL original no MongoDB e realiza um redirecionamento HTTP **302 (Found)**.

---

## 🗄️ Estrutura de Dados (MongoDB)

A aplicação gerencia documentos na collection `urls` com o seguinte esquema:

```json
{
  "_id": "676f4a...",
  "originalUrl": "[https://www.google.com](https://www.google.com)",
  "shortCode": "a7B2x",
  "createdAt": "2025-12-27T20:38:05Z"
}

```

---

## ⚠️ Troubleshooting

Se você encontrar o erro `Command aggregate requires authentication (code 13)`:

1. **Limpeza de Volumes:** Pare o Docker com `docker-compose down -v` (o `-v` é crucial para remover volumes de dados antigos/desatualizados).
2. **String de Conexão:** Verifique se o parâmetro `?authSource=admin` está presente no final da sua URI de conexão no `application.properties`.
3. **Reinicialização:** Execute `docker-compose up -d` novamente.

---

**Desenvolvido por [Mateus Alves**](https://www.google.com/search?q=https://github.com/matalvesdev)

```
