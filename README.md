# 🎓 CrudAlumnos JavaFX

## 📋 Descripción
Aplicación de escritorio para la gestión de alumnos con interfaz gráfica.
Permite insertar, modificar, eliminar y buscar alumnos conectando con una base de datos MySQL.

## 🛠️ Tecnologías usadas
- Java 
- JavaFX
- JDBC
- MySQL
- Eclipse IDE
- SceneBuilder

## ⚙️ Requisitos previos
- JDK 17 o superior
- JavaFX SDK
- MySQL / XAMPP
- Conector JDBC mysql-connector-j

## 🗄️ Configuración de la base de datos
1. Arranca MySQL con XAMPP
2. Crea la base de datos `bdprueba`
3. Crea la tabla:
```sql
CREATE TABLE pruebadb (
    dni INT PRIMARY KEY,
    nombre VARCHAR(50),
    edad INT
);
```

## 🚀 Cómo ejecutarlo
1. Clona el repositorio
2. Añade el conector JDBC al Build Path
3. Configura la BD en `ConexionBD.java`
4. Ejecuta `Main.java`

## ✨ Funcionalidades
- ✅ Listar alumnos
- ✅ Insertar alumno
- ✅ Modificar alumno
- ✅ Eliminar alumno
- ✅ Buscador en tiempo real
- ✅ Menú con Salir y Acerca de
- ✅ Barra de estado con mensajes

## 👤 Autor
**Xatoss** — Estudiante DAW
