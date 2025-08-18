
# 📚 Forum Hub Challenge

[![Java](https://img.shields.io/badge/Java-17-007396?logo=java\&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0-6DB33F?logo=springboot\&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-336791?logo=postgresql\&logoColor=white)](https://www.postgresql.org/)
[![JWT](https://img.shields.io/badge/JWT-Security-000000?logo=jsonwebtokens\&logoColor=white)](https://jwt.io/)

Este projeto foi desenvolvido como parte do **Desafio Forum Hub**, proposto pela **Alura** em parceria com o programa **Oracle Next Education (ONE)**.
O objetivo é construir uma **API REST de fórum** para o cadastro de tópicos, mensagens e respostas, com autenticação via JWT.

---

## 🚀 Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Spring Security + JWT**
* **Spring Data JPA (Hibernate)**
* **PostgreSQL**
* **Maven**

---

## ⚙️ Funcionalidades

* ✅ Cadastro e autenticação de usuários (JWT)
* ✅ Criação e listagem de tópicos
* ✅ Postagem de mensagens dentro dos tópicos
* ✅ Respostas a mensagens
* ✅ Documentação automática com **SpringDoc OpenAPI (Swagger)**
* ✅ Proteção de rotas com Spring Security

---

## 🔧 Como Rodar o Projeto

1. Clone o repositório:

```bash
git clone https://github.com/igomarcelino/Forum-Hub-Challenge-Alura.git
cd Forum-Hub-Challenge-Alura
```

2. Configure o banco de dados PostgreSQL no arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/forum_hub
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

3. Gere as **chaves RSA** para o JWT (veja abaixo).

4. Instale as dependências e rode o projeto:

```bash
./mvnw spring-boot:run
```

5. Acesse a documentação da API no navegador:

```
http://localhost:8080/swagger-ui.html
```

---

## 🔐 Geração das Chaves RSA

O projeto utiliza **JWT (JSON Web Token)** para autenticação. Para assinar e validar os tokens, é necessário gerar um **par de chaves RSA (privada e pública)**.

### 1️⃣ Gerando as chaves com OpenSSL

```bash
# Gerar a chave privada (app.key)
openssl genrsa -out app.key 2048

# Extrair a chave pública (app.pub)
openssl rsa -in app.key -pubout -out app.pub
```

Isso criará dois arquivos:

* **app.key** → chave privada usada para assinar os tokens.
* **app.pub** → chave pública usada para validar os tokens.

---

### 2️⃣ Adicionando ao projeto

Coloque os arquivos dentro da pasta `src/main/resources/`:

```
src/main/resources/app.key  
src/main/resources/app.pub  
```

E configure no `application.properties`:

```properties
jwt.public.key=classpath:app.pub
jwt.private.key=classpath:app.key
```

---

### 3️⃣ Segurança

⚠️ **Nunca commit suas chaves no repositório público.**
Adicione ao `.gitignore` e gere novamente em cada ambiente (desenvolvimento, homologação e produção).

---

## 📌 Endpoints Principais

* `POST /auth/login` → autenticação e geração de token JWT
* `POST /topicos` → criação de um novo tópico
* `GET /topicos` → listagem de tópicos
* `POST /mensagens` → envio de mensagem em um tópico
* `POST /respostas` → resposta a uma mensagem

---

## 🏆 Créditos

Este projeto foi desenvolvido como parte do **Desafio Forum Hub**, no programa **Oracle Next Education (ONE)** em parceria com a **Alura**.
Foi um tempo de muito aprendizado, e posso afirmar que muito desafiador, sobre aprender novas maneiras de criar uma aplicacao Rest com Spring-Framework.

---

👉 Quer que eu já prepare também um **.gitignore atualizado** para incluir as chaves (`app.key` e `app.pub`) e evitar que você suba elas sem querer no GitHub?
