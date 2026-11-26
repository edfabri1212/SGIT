# Sistema de Gestión de Inventario Tecnológico (SGIT)

Proyecto web CRUD para administrar equipos tecnológicos, categorías, ubicaciones, asignaciones y mantenimientos.

## Tecnologías
- Java 21
- Spring Boot 3.5
- Maven
- Spring MVC + Thymeleaf + Bootstrap 5
- Spring Data JPA / Hibernate
- PostgreSQL

## Abrirlo en IntelliJ IDEA
1. Extrae el ZIP en una carpeta de tu computadora.
2. IntelliJ: **File → Open** y selecciona la carpeta extraída (la raíz donde está `pom.xml`). No crees un proyecto nuevo.
3. Acepta Trust Project si aparece. Espera que Maven cargue las dependencias.
4. Configura JDK 21 en File → Project Structure → Project.
5. En PostgreSQL crea la base: `CREATE DATABASE inventario_tecnologico;`
6. Edita `src/main/resources/application.properties` y configura la contraseña real local.
7. Ejecuta `src/main/java/com/example/sgit/Application.java`.
8. Navega a http://localhost:8080.

## Módulos CRUD
- Dashboard
- Equipos tecnológicos
- Categorías
- Ubicaciones
- Asignaciones
- Mantenimientos

Al iniciar por primera vez, se agregan categorías y ubicaciones de ejemplo si sus tablas están vacías.

## Configuración de PostgreSQL local
Valores por defecto (ajusta usuario y contraseña):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/inventario_tecnologico
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD
```

## Compilar JAR
Desde IntelliJ Terminal (en la raíz): `mvn clean package`
El archivo se crea en `target/sistema-inventario-tecnologico-0.0.1-SNAPSHOT.jar`.

## Variables de entorno para despliegue
`DB_URL`, `DB_USER`, `DB_PASS`, `PORT`.

## Docker
El Dockerfile espera que el JAR se haya generado con Maven previamente.
