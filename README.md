<div align="center">
  <h1>Site by Lari · Studio Gallery Web</h1>
  <p><strong>Plataforma web full-stack em Java 17, Spring Boot, Thymeleaf, MySQL e Google Drive API v3 para gestão de galerias audiovisuais e entrega protegida a clientes.</strong></p>

  <p>
    <img src="https://img.shields.io/badge/Java_17-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 17" />
    <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/Thymeleaf-005F0F?style=flat-square&logo=thymeleaf&logoColor=white" alt="Thymeleaf" />
    <img src="https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white" alt="MySQL" />
    <img src="https://img.shields.io/badge/Google_Drive_API_v3-4285F4?style=flat-square&logo=googledrive&logoColor=white" alt="Google Drive API" />
    <img src="https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white" alt="Docker" />
  </p>

  <p>
    <a href="https://sitebylari.onrender.com/">
      <img src="https://img.shields.io/badge/Acessar_Site_em_Produ%C3%A7%C3%A3o-131a29?style=for-the-badge&logo=springboot&logoColor=c1f17b" alt="Site em Produção" />
    </a>
    <a href="https://arthur-jonathan.github.io/demos/studio-gallery.html">
      <img src="https://img.shields.io/badge/Testar_Demo_Interativa-1b2438?style=for-the-badge&logo=googlechrome&logoColor=38bdf8" alt="Demo Studio Gallery" />
    </a>
  </p>

  <img src="https://raw.githubusercontent.com/Arthur-jonathan/Arthur-jonathan/main/assets/site-by-lari.jpg" alt="Site by Lari — Em Produção" width="100%" />
</div>

---

## Sobre o Projeto

Desenvolvido para atender um estúdio real de **filmmaker e fotografia**, o sistema resolve a publicação de portfólio público e a entrega privada de ensaios/filmes para clientes sem duplicar armazenamento: o administrador cadastra apenas o link da pasta do **Google Drive**, e o back-end extrai o ID e consome a **Google Drive API v3** para renderizar fotos e vídeos automaticamente.

## Arquitetura & Organização

```text
src/main/java/br/com/studiofilmmaker/
├── SistemaGaleriaApplication.java
├── controller/
│   └── GaleriaWebController.java   # Rotas MVC (portfólio público, login de cliente e CRUD admin)
├── dto/
│   └── MidiaDriveDTO.java          # Representação tipada dos arquivos retornados pelo Google Drive
├── entity/
│   └── Galeria.java                # Metadados da coleção, visibilidade e credenciais de acesso
├── repository/
│   └── GaleriaRepository.java      # Persistência Spring Data JPA / MySQL
└── service/
    ├── GaleriaService.java         # Regras de negócio, autenticação de coleção e CRUD
    └── GoogleDriveService.java     # Integração REST com Google Drive API v3
```

## Principais Funcionalidades

- **Vitrine Editorial Responsiva:** apresentação de coleções públicas de fotografia e cinema com identidade visual autoral.
- **Integração Direta ao Google Drive API v3:** leitura dinâmica de imagens e vídeos a partir de pastas compartilhadas.
- **Área Exclusiva do Cliente:** coleções privadas acessadas mediante código/credencial individual por evento.
- **Gestão Completa (CRUD MVC):** criação, edição e exclusão de galerias persistidas em **MySQL**.

## Como Executar Localmente

1. Configure o banco **MySQL** e informe sua chave `google.drive.api.key` em `src/main/resources/application.properties`.
2. Inicie com o Maven Wrapper:
   ```bash
   git clone https://github.com/Arthur-jonathan/studio-gallery-web.git
   cd studio-gallery-web
   ./mvnw spring-boot:run
   ```
3. Acesse `http://localhost:8080`.

---

<div align="center">
  <sub>Desenvolvido por <strong>Arthur Lima</strong> · <a href="https://arthur-jonathan.github.io/">Portfólio 3D</a> · <a href="https://www.linkedin.com/in/arthur-jonathan-lima/">LinkedIn</a></sub>
</div>
