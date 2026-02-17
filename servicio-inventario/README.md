# Servicio Inventario

Servicio de inventario desarrollado con Spring Boot 3 y Maven.

## Características

- Spring Boot 3.2.2
- Spring Web - Para REST APIs
- Spring Data JPA - Para acceso a datos
- H2 Database - Base de datos en memoria
- Lombok - Reducir código boilerplate
- Java 17

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior

## Estructura del Proyecto

```
servicio-inventario/
├── src/
│   ├── main/
│   │   ├── java/com/ejemplo/inventario/
│   │   │   └── ServicioInventarioApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/ejemplo/inventario/
│           └── ServicioInventarioApplicationTests.java
└── pom.xml
```

## Cómo Ejecutar

### Ejecutar con Docker

#### 1. Construir la imagen Docker

Desde la carpeta `servicio-inventario`, ejecuta:

```bash
docker build -t servicio-inventario:latest .
```

#### 2. Ejecutar el contenedor

```bash
docker run -p 8080:8080 servicio-inventario:latest
```

La aplicación estará disponible en `http://localhost:8080`

#### 3. Acceso a H2 Console

Después de iniciar la aplicación, accede a:
`http://localhost:8080/h2-console`

Credenciales:

- JDBC URL: `jdbc:h2:mem:testdb`
- User: `sa`
- Password: (dejar en blanco)

### Ejecución local (sin Docker)

#### Compile el proyecto

```bash
mvn clean compile
```

#### Ejecute la aplicación

```bash
mvn spring-boot:run
```

La aplicación se ejecutará en `http://localhost:8080`

### Ejecute los tests

```bash
mvn test
```

## Dependencias Principales

- **spring-boot-starter-web**: Para crear REST APIs
- **spring-boot-starter-data-jpa**: Para acceso a datos con JPA
- **h2**: Base de datos embebida para desarrollo y testing
- **lombok**: Para reducir código boilerplate con anotaciones

## Próximos Pasos

1. Crear entidades (@Entity) para tus modelos
2. Crear repositorios (Repository) para acceso a datos
3. Crear servicios (Service) para lógica de negocio
4. Crear controladores (Controller) para endpoints REST
