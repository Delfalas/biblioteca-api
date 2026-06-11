# 📚 Biblioteca API

API REST desenvolvida com **Java 21**, **Spring Boot 3**, **Spring Security**, **JWT**, **JPA/Hibernate** e **Swagger/OpenAPI**, com o objetivo de gerenciar **Autores**, **Obras** e **Usuários**, aplicando autenticação e autorização baseada em papéis (*roles*).

Projeto desenvolvido para fins acadêmicos e de estudo das principais práticas de desenvolvimento backend com Spring Boot.

---

## 🚀 Tecnologias Utilizadas

* Java 21
* Spring Boot 3.3.x
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA
* Hibernate
* H2 Database / MySQL
* Maven
* Lombok
* Swagger / OpenAPI
* JUnit 5
* Mockito

---

## 📋 Funcionalidades

### 🔐 Autenticação

* Login utilizando e-mail e senha
* Geração de Token JWT
* Senhas criptografadas com BCrypt
* Controle de acesso baseado em Roles

### 👤 Usuários

* Cadastro de usuários
* Consulta de usuários
* Exclusão de usuários
* Roles:

  * ROLE_ADMIN
  * ROLE_USER

### ✍️ Autores

* Cadastro de autores
* Consulta de autores
* Atualização de autores
* Exclusão de autores

### 📖 Obras

* Cadastro de obras
* Consulta de obras
* Atualização de obras
* Exclusão de obras

---

# 🔑 Controle de Permissões

## ROLE_ADMIN

Possui acesso total à API:

* Criar autores
* Atualizar autores
* Excluir autores
* Criar obras
* Atualizar obras
* Excluir obras
* Gerenciar usuários
* Consultar todos os registros

## ROLE_USER

Possui acesso apenas para consulta:

### Autores

* GET /autores
* GET /autores/{id}

### Obras

* GET /obras
* GET /obras/{id}

Qualquer tentativa de cadastro, alteração ou exclusão retorna:

```http
403 Forbidden
```

---

# 🏗️ Regras de Negócio

## Autor

| Campo              | Regra                                |
| ------------------ | ------------------------------------ |
| Nome               | Obrigatório                          |
| Sexo               | Opcional                             |
| E-mail             | Obrigatório, único                   |
| Data de nascimento | Obrigatória                          |
| País de origem     | Obrigatório                          |
| CPF                | Obrigatório para autores brasileiros |

### Validações

* E-mail único
* CPF único
* CPF obrigatório para autores do Brasil

---

## Obra

| Campo              | Regra                 |
| ------------------ | --------------------- |
| Nome               | Obrigatório           |
| Descrição          | Máximo 240 caracteres |
| Data de publicação | Opcional              |
| Data de exposição  | Opcional              |

### Regra

Pelo menos uma das datas deve ser informada:

* Data de publicação
* Data de exposição

---

# 🔗 Relacionamento

## Many-to-Many

Um autor pode possuir várias obras.

Uma obra pode possuir vários autores.

```text
Autor
   ↕
ManyToMany
   ↕
Obra
```

---

# 📂 Estrutura do Projeto

```text
src/main/java/com/javanauta/biblioteca_api

├── config
│   ├── AdminInitializer
│   └── OpenApiConfig
│
├── controller
│   ├── AuthController
│   ├── UsuarioController
│   ├── AutorController
│   └── ObraController
│
├── dto
│
├── entity
│   ├── Usuario
│   ├── Autor
│   ├── Obra
│   └── Role
│
├── repository
│
├── security
│   ├── SecurityConfig
│   ├── JwtAuthenticationFilter
│   ├── CustomUserDetailsService
│   └── SecurityUserDetails
│
├── service
│   ├── UsuarioService
│   ├── AutorService
│   ├── ObraService
│   └── JwtService
│
├── validation
│
└── exception
```

---

# 🔐 Fluxo de Autenticação

## 1 - Realizar Login

```http
POST /auth/login
```

### Request

```json
{
  "email": "admin@admin.com",
  "senha": "123456"
}
```

### Response

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## 2 - Autorizar no Swagger

Clique em:

```text
Authorize
```

Informe:

```text
Bearer SEU_TOKEN
```

Exemplo:

```text
Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

# 👨‍💻 Usuário Administrador Padrão

Ao iniciar a aplicação pela primeira vez é criado automaticamente:

```text
Email:
admin@admin.com

Senha:
123456

Role:
ROLE_ADMIN
```

---

# 📚 Documentação Swagger

Após iniciar a aplicação:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# ▶️ Executando o Projeto

## Clonar repositório

```bash
git clone https://github.com/seu-usuario/biblioteca-api.git
```

## Entrar na pasta

```bash
cd biblioteca-api
```

## Compilar

```bash
mvn clean install
```

## Executar

```bash
mvn spring-boot:run
```

---

# 🧪 Testes

O projeto possui testes unitários para:

* Services
* Controllers
* Regras de negócio
* Exceções
* Validações

Executar:

```bash
mvn test
```

Compilar e executar todos os testes:

```bash
mvn clean install
```

---

# 🎯 Objetivos Acadêmicos

Este projeto foi desenvolvido para praticar conceitos fundamentais de desenvolvimento backend:

* Arquitetura em camadas
* APIs REST
* Spring Boot
* Spring Security
* JWT
* Controle de acesso por Roles
* JPA/Hibernate
* Relacionamentos Many-to-Many
* Validações customizadas
* Tratamento global de exceções
* Testes unitários com JUnit e Mockito
* Documentação com Swagger

---

# 📄 Licença

Projeto desenvolvido exclusivamente para fins acadêmicos e de aprendizado.

---

Desenvolvido por **Vinicius Dantas** 🚀
