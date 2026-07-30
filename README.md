# Logistics Management System — Java MVC Web App

Web application for managing trucks, drivers, and trips with **role-based access control**. Built with Java Servlets and JSP following the MVC pattern, backed by MySQL via JDBC.

## Features

- **Role-based access:** Admin and Driver roles with separate views and permissions
- **Admin panel:** Full CRUD for trucks, drivers, and trip assignments
- **Driver panel:** View assigned trips and authorization status
- **Session management:** Login / Logout with HTTP session control
- **SQL script included:** Ready-to-run database schema

## Architecture

```
Browser
   │
   ▼
┌──────────────────────────────┐
│       Servlet Layer          │  ← Controllers (MVC)
│  LoginServlet                │
│  AdminCamionServlet          │
│  AdminChoferServlet          │
│  AdminViajeServlet           │
│  AdminChoferCamionServlet    │
│  ChoferViajeServlet          │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│       Service Layer          │  ← Business logic
│  CamionService               │
│  ChoferService               │
│  ViajeService                │
│  UsuarioService ...          │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│        DAO Layer             │  ← JDBC implementations
│  + Factory Pattern           │
└──────────────┬───────────────┘
               │
               ▼
           MySQL DB
```

## Technologies

- **Language:** Java 11
- **Web:** Servlets + JSP
- **Database access:** JDBC
- **Database:** MySQL 8
- **Build:** Maven (multi-module)
- **Frontend:** JSP + JavaScript
- **IDE:** IntelliJ IDEA

## Modules

| Module | Description |
|---|---|
| `logistica-dao` | Domain entities, DAO interfaces & JDBC implementations, Service layer, DB script |
| `logistica-mvc` | Servlets (controllers), JSP views (admin & driver), session management |

## Domain

- **Camion** — trucks with capacity and status
- **Chofer** — drivers with license category
- **ChoferCamion** — truck-driver assignments
- **Viaje** — trips with origin, destination, and distance
- **Usuario** — system users with role (admin / driver)

## Setup

### Prerequisites
- Java 11+
- Maven 3.6+
- MySQL 8+
- Apache Tomcat 9+

### 1. Database

Run the included SQL script to create the schema and seed data:

```bash
mysql -u YOUR_DB_USER -p < logistica-dao/src/main/resources/script.sql
```

### 2. Configuration

Copy the example config file and fill in your credentials:

```bash
cp logistica-dao/src/main/resources/config.properties.example \
   logistica-dao/src/main/resources/config.properties
```

Edit `config.properties`:

```properties
db.host=localhost
db.port=3306
db.name=logistica
db.usuario=YOUR_DB_USER
db.password=YOUR_DB_PASSWORD
```

### 3. Build

```bash
mvn clean install
```

### 4. Deploy

Deploy `logistica-mvc/target/logistica-mvc.war` to Apache Tomcat 9, then open:

```
http://localhost:8080/logistica-mvc
```

## Patterns Applied

- **MVC Pattern** — Servlets as controllers, JSP as views, domain objects as model
- **DAO Pattern** with interfaces and JDBC implementations
- **Factory Pattern** for DAO instantiation
- **Service Layer** for business logic separation
- **Session-based authentication** with role-based routing
