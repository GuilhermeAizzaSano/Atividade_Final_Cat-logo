# Catálogo de Produtos

Aplicação Spring Boot para gerenciamento de produtos, categorias, usuários e auditoria.

## Requisitos

- Java 17
- Maven 3.9+ ou uso do Maven Wrapper (`mvnw`)
- PostgreSQL

## Como rodar

1. Clone o repositório:

```bash
git clone https://github.com/GuilhermeAizzaSano/Atividade_Final_Cat-logo.git
cd Atividade_Final_Cat-logo
```

2. Crie um banco PostgreSQL com o nome `catalogo_db`.

3. Configure as credenciais do banco no arquivo `src/main/resources/application.properties`.

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/catalogo_db
spring.datasource.username=postgres
spring.datasource.password=sua_senha
```

4. Execute a aplicação:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

5. Acesse no navegador:

```text
http://localhost:8080
```

## Primeiro acesso

Ao iniciar com a base vazia, o sistema cria automaticamente o usuário administrador:

- Usuário: `admin`
- Senha: `admin123`

## Observações

- O projeto está configurado para usar PostgreSQL por padrão.
- O arquivo `src/main/resources/exemple.application.properties` pode ser usado como referência de configuração.
