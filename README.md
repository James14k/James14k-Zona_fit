# Zona Fit - Sistema de Gestión de Clientes

Sistema de gestión de clientes para gimnasio desarrollado con **Spring Boot** y una interfaz gráfica **Swing UI**.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-green)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)

## Descripción

Zona Fit es una aplicación de escritorio que permite gestionar los clientes de un gimnasio. Incluye funcionalidades CRUD completas (Crear, Leer, Actualizar y Eliminar) con una interfaz gráfica moderna usando el tema FlatLaf Darcula.

## Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 4.0.1**
- **Spring Data JPA** - Persistencia de datos
- **MySQL** - Base de datos
- **Lombok** - Reducción de código boilerplate
- **Swing UI** - Interfaz gráfica
- **FlatLaf** - Tema moderno (Darcula)

## Estructura del Proyecto

```
src/main/java/com/zona_fit/
├── ZonaFitSwing.java          # Clase principal (punto de entrada)
├── gui/
│   └── ZonaFitForma.java      # Interfaz gráfica Swing
├── model/
│   └── Cliente.java           # Entidad JPA
├── repository/
│   └── ClienteRepository.java # Repositorio JPA
└── service/
    ├── IClienteService.java   # Interfaz del servicio
    └── ClienteServiceImpl.java # Implementación del servicio
```

## Modelo de Datos

### Cliente

| Campo     | Tipo    | Descripción                         |
| --------- | ------- | ----------------------------------- |
| id        | Integer | Identificador único (auto-generado) |
| nombre    | String  | Nombre del cliente                  |
| apellido  | String  | Apellido del cliente                |
| membresia | Integer | Número de membresía (único)         |

## Configuración

### Requisitos Previos

- Java 21 o superior
- MySQL Server
- Maven

### Base de Datos

Configura la conexión a MySQL en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/zona_fit_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
```

### Crear la Base de Datos

```sql
CREATE DATABASE zona_fit_db;
```

## Ejecución

### Usando Maven Wrapper

```bash
# En macOS/Linux
./mvnw spring-boot:run

# En Windows
mvnw.cmd spring-boot:run
```

### Usando Maven instalado

```bash
mvn spring-boot:run
```

## Funcionalidades

- **Listar clientes** - Visualiza todos los clientes en una tabla
- **Agregar cliente** - Crea nuevos registros de clientes
- **Modificar cliente** - Edita la información de clientes existentes
- **Eliminar cliente** - Elimina clientes del sistema
- **Validación de campos** - Verifica que los datos ingresados sean válidos
- **Membresía única** - Cada cliente tiene un número de membresía único

## Interfaz de Usuario

La aplicación utiliza el tema **FlatLaf Darcula** que proporciona una apariencia moderna y oscura, mejorando la experiencia visual del usuario.

---

Desarrollado usando Spring Boot y Swing
