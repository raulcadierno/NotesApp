# Notes App - Spring Boot

Una aplicación RESTful para gestionar notas personales, construida con **Spring Boot**, **Spring Data JPA** y **PostgreSQL**.  
Permite crear, leer, actualizar y eliminar notas (CRUD) y está preparada para aprendizaje y pruebas de APIs REST.

---

## 🚀 Características

- CRUD completo de notas
- Validación de datos (`@NotBlank`, `@Size`)
- Logs de operaciones (`Slf4j`)
- Timestamps automáticos: `createdAt` y `lastModified`
- Documentación de API con Swagger/OpenAPI
- Persistencia en PostgreSQL

---

## 📦 Tecnologías

- Java 17+
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Swagger/OpenAPI
- Maven
- Lombok

---

## 🛠️ Instalación y ejecución

1. Clona el repositorio:

```bash
git clone https://github.com/tu-usuario/notesApp.git
cd notes-app
```

2. Configura la base de datos PostgreSQL en ```src/main/resources/application.properties:```

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/notes_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

Ejecuta la aplicación:
```bash
mvn spring-boot:run
```

Accede a la API:

Swagger UI: ```http://localhost:8080/swagger-ui/index.html```

Endpoints REST:
```
| Método | URL         | Descripción                   |
|:------:|:-----------|:-------------------------------|
| GET    | /notes      | Listar todas las notas        |
| GET    | /notes/{id} | Obtener nota por ID           |
| POST   | /notes      | Crear una nueva nota          |
| PUT    | /notes/{id} | Actualizar una nota existente |
| DELETE | /notes/{id} | Eliminar nota por ID          |
```

Ejemplo para crear una nota:
 ```jsonpath
POST /notes
{
  "title": "Mi primera nota",
  "content": "Este es el contenido de la nota"
}
```
Respuesta esperada:
```json
{
  "id": 1,
  "title": "Mi primera nota",
  "content": "Este es el contenido de la nota",
  "createdAt": "2025-11-19T18:26:20.574",
  "lastModified": "2025-11-19T18:26:20.574"
}
```
---
## 🧪 Testing

Tests unitarios con JUnit 5 y Mockito

Integration tests con @SpringBootTest

Ejecutar tests:
```bash
mvn test
```
---
## 📌 Contribuciones

Si quieres contribuir:

- Haz un fork del repositorio
- Crea tu feature branch:
```bash 
  git checkout -b feature/nueva-funcionalidad
```
- Haz commit de tus cambios:
```bash 
  git commit -m 'Agrega nueva funcionalidad'
```
- Haz push a la rama 
```bash
  git push origin feature/nueva-funcionalidad
```
- Crea un Pull Request
---
## 📄 Licencia

Este proyecto está bajo la licencia MIT.