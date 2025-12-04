# 🚀 EntregaFinal API - Gestión de Usuarios, Pedidos y Productos

Esta es una API REST desarrollada con **Spring Boot** para la gestión de **usuarios**, **productos** y **pedidos**.  
Permite registrar usuarios, crear pedidos asociados a un usuario, y consultar, crear, modificar y eliminar productos.  
La API utiliza **JPA/Hibernate** para persistencia en base de datos y sigue buenas prácticas con DTOs para entrada y salida.

---

## 🛠 Tecnologías

- 🟢 Java 17
- 🌱 Spring Boot 3
- 🗄 JPA / Hibernate
- 🐬 MySQL (u otra base compatible con JPA)
- 📦 Maven
- ✨ Lombok

---

## 📁 Estructura del proyecto

- **Model**: Entidades `Usuario`, `Pedido`, `LineaPedido`, `Producto`.
- **DTO**: Objetos de transferencia para entrada y salida (`UsuarioDTO`, `PedidoDTO`, `ProductoDTO`, `PedidoResponseDTO`, etc.).
- **Repository**: Interfaces JPA (`UsuarioRepository`, `PedidoRepository`, `ProductoRepository`).
- **Service**: Lógica de negocio (`UsuarioService`, `PedidoService`, `ProductoService`).
- **Controller**: Endpoints REST (`UsuarioController`, `ProductoController`).

---

## 🛎 Endpoints

### 👤 Usuarios

### 🛍️ Productos




