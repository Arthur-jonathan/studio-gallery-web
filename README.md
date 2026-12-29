# Studio Gallery Web — Gestão de Galerias e Portfólio Filmmaker

Aplicação web full-stack desenvolvida em **Java 17**, **Spring Boot**, **Thymeleaf**, **Spring Data JPA**, **MySQL** e integração com a **Google Drive API** para organização de galerias públicas e entregas protegidas para clientes.

> **Portfólio 3D Interativo:** [arthur-jonathan.github.io](https://arthur-jonathan.github.io/)

## Funcionalidades
- Cadastro, listagem e gerenciamento de galerias de fotos e vídeos (MVC/CRUD).
- Integração com **Google Drive API v3** para extração de IDs de pastas/links e listagem automática de mídias.
- Área exclusiva de acesso para clientes com tela de login por galeria.

## Tecnologias
- Java 17
- Spring Boot (Web, Data JPA, Thymeleaf, Validation)
- MySQL
- Google Drive API (REST)
- HTML5 / CSS3 / Thymeleaf

## Como executar localmente
1. Configure o MySQL e sua chave em `src/main/resources/application.properties` (`google.drive.api.key`).
2. Execute:
   ```bash
   ./mvnw spring-boot:run
   ```
