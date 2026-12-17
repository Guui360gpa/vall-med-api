# Voll.med Web Application: Spring Security

> **Aviso:** este projeto foi desenvolvido como parte da trilha de cursos de **Spring Security da [Alura](https://www.alura.com.br/)**.
> O código-base, a ideia da aplicação e o layout são do material do curso (repositório original: [alura-cursos/3866-seguranca-java-2](https://github.com/alura-cursos/3866-seguranca-java-2)).
> Este repositório registra os meus estudos: o que implementei seguindo as aulas e as adaptações que fiz durante a trilha.

## Sobre o projeto

A **Voll.med** é uma clínica médica fictícia. Esta é a aplicação web (MVC com Thymeleaf) para o gerenciamento de:

- **Médicos**: cadastro, edição, listagem e exclusão
- **Pacientes**: cadastro, edição, listagem e exclusão
- **Consultas**: agendamento, edição, listagem e cancelamento

O foco do curso é proteger a aplicação com o **Spring Security**: autenticação, autorização por perfil e boas práticas de segurança em aplicações web.

## Tecnologias

- Java 17
- Spring Boot 3.3.0
- Spring Security (com `thymeleaf-extras-springsecurity6`)
- Spring Data JPA
- Spring Validation
- Thymeleaf + Thymeleaf Layout Dialect
- Flyway (migrations)
- MySQL
- Maven

## Segurança implementada

- **Login com formulário** personalizado (`/login`) e logout
- **Senhas criptografadas** com `BCryptPasswordEncoder`
- **Remember-me** ("lembrar de mim")
- **Proteção CSRF** habilitada
- **Perfis de acesso** (`ATENDENTE`, `MEDICO` e `PACIENTE`) armazenados na tabela `usuarios`
- **Autorização por método** com `@EnableMethodSecurity` e `@PreAuthorize`
- **Criação automática de usuário** ao cadastrar médicos e pacientes (o `id` do usuário é o mesmo do médico/paciente)

### Regras de acesso

| Funcionalidade                         | ATENDENTE | PACIENTE              | MEDICO                |
|----------------------------------------|:---------:|:---------------------:|:---------------------:|
| Listar médicos                         | ✅        | ✅                    | ❌                    |
| Cadastrar / editar / excluir médicos   | ✅        | ❌                    | ❌                    |
| Gerenciar pacientes                    | ✅        | ❌                    | ❌                    |
| Listar consultas                       | ✅ todas  | ✅ apenas as próprias | ✅ apenas as próprias |
| Agendar / editar consultas             | ✅        | ✅ apenas as próprias | ❌                    |
| Cancelar consultas                     | ✅        | ✅ apenas as próprias | ✅ apenas as próprias |

### Credenciais dos usuários criados automaticamente

| Perfil   | Login (e-mail)          | Senha inicial |
|----------|-------------------------|---------------|
| Médico   | e-mail do cadastro      | CRM           |
| Paciente | e-mail do cadastro      | CPF           |

> O usuário com perfil `ATENDENTE` não é criado pela aplicação. Insira-o manualmente no banco, com a senha já criptografada em BCrypt.

## Como executar

### Pré-requisitos

- Java 17+
- MySQL rodando em `localhost:3306`

### Configuração

Ajuste usuário e senha do banco em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost/vollmed_web?createDatabaseIfNotExist=true
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

O banco `vollmed_web` é criado automaticamente, e o Flyway aplica as migrations (`V1` a `V8`) na inicialização.

### Rodando

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

Acesse: http://localhost:8080

## Estrutura

```
src/main/java/med/voll/web_application
├── controller/          # Controllers MVC (consultas, médicos, pacientes, login)
├── domain/
│   ├── consulta/        # Entidade, repositório, service e DTOs de consultas
│   ├── medico/
│   ├── paciente/
│   └── usuario/         # Usuario (UserDetails), Perfil e UsuarioService
└── infra/
    ├── exception/       # Tratamento de erros
    └── security/        # ConfiguracoesSeguranca (SecurityFilterChain, PasswordEncoder)
```

## Créditos

- Projeto-base e conteúdo: **[Alura](https://www.alura.com.br/)**, trilha de Spring Security
- Implementação durante os estudos: [@Guui360gpa](https://github.com/Guui360gpa)
