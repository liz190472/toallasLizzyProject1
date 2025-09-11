# toallasLizzyProject1

- Proyecto Demo – _Comercializadora de Toallas Lizzy_  
- Curso: _ADSO 2025_  
- Ficha: _2983215_  
- Estudiante: _Elizabeth Hernandez Aroca_  

---

## 📌 Descripción del Proyecto

Este proyecto es una **aplicación web en Java con REST API** diseñada para la gestión de productos de la comercializadora **Toallas Lizzy**.  
Permite realizar operaciones CRUD (Crear, Listar, Actualizar y Eliminar) conectándose a una base de datos **MySQL**, haciendo validaciones con Postman

---

## 🚀 Tecnologías utilizadas

- **Java 21**  
- **Maven**  
- **Hibernate ORM**  
- **Jakarta RESTful Web Services (JAX-RS)**  
- **MySQL**  
- **XAMPP** (para el servidor de base de datos)  
- **Postman** (para pruebas de la API)
  
## Descargas Necesarias
Antes de ejecutar el proyecto, debia estar instalado:
- JDK 21 (Java Development Kit)
- Apache NetBeans IDE 25
- XAMPP (incluye MySQL y phpMyAdmin)
- MySQL Connector/J (Versión 8.0.32)
- Postman

---

## 📂 Estructura del Proyecto

```plaintext
toallasLizzyProject1/
│
├── src/main/java/com/mycompany/toallaslizzyproject1/
│   ├── api/              # Endpoints REST ((Usuario-Producto)Resource.java)
│   ├── dao/              # Acceso a datos ((Usuario-Producto)DAO.java)
│   ├── model/            # Entidades JPA ((Usuario-Producto).java)
│   └── util/             # Configuración de Hibernate (ToallasLizzyProject1Util.java)
│
├── src/main/resources/
│   └── hibernate.cfg.xml # Configuración de Hibernate con MySQL
│
└── pom.xml               # Dependencias del proyecto
---
```
## Base de Datos(MYSQL) – toallas_lizzy
La base de datos contiene 24 tablas (clientes, pedidos, ventas, proveedores, inventario, etc.), pero en este proyecto demo solo se implementan 2 módulos principales:
- `Usuario` → Para manejar el acceso de usuarios al sistema.
- `Producto` → Para la gestión de productos en inventario.
  
---
```
```
### - Ejemplo de las tablas

```sql
CREATE TABLE Producto (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Referencia VARCHAR(255) NOT NULL,
    Gramos DOUBLE,
    Tamano VARCHAR(50),
    Color VARCHAR(50),
    PrecioUnitario DOUBLE,
    CantidadStock INT,
    Estado VARCHAR(50)
);
```

```sql
CREATE TABLE Usuario (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(255) NOT NULL,
    Email VARCHAR(255) UNIQUE,
    Telefono VARCHAR(20),
    rol_id INT
);
```

## Ejecución del Proyecto

- iniciar XAMPP y levantar MySQL.  

- Crear la base de datos con el script SQL mostrado arriba.

- Configurar hibernate.cfg.xml con el usuario y clave de MySQL.

- Abrir el proyecto en NetBeans.

- validar con postman.** -> pruebas CRUD de usuarios,login y producto.
----

> **💡 Importante:**
La lógica implementada corresponde únicamente a los módulos `Usuario`, `login` y `Producto`, aunque la `BD` incluye más tablas para un futuro desarrollo completo.




