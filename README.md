# Gestión de Biblioteca

Aplicación de escritorio CRUD para administrar libros de una biblioteca escolar.
Está desarrollada con Java 17, JavaFX, FXML, Maven y JDBC para MySQL.

## Requisitos

- Microsoft OpenJDK 17.
- MySQL Server.

## Preparar la base de datos

Ejecuta `src/main/resources/sql/biblioteca.sql` en MySQL. Después, configura
URL, usuario y contraseña en las constantes de `ConexionDB.java`.

## Ejecutar desde IntelliJ IDEA

Abre el proyecto como proyecto Maven y ejecuta `jake.sanchez.Launcher`.
También puedes iniciar la aplicación desde una terminal con:

```shell
mvnw.cmd clean javafx:run
```

## Estructura principal

- `model`: entidad `Libro` y operaciones JDBC en `LibroDAO`.
- `controller`: eventos, validaciones y actualización de la vista.
- `resources/view`: formulario y tabla definidos en FXML.
- `resources/css`: estilos de la interfaz.
- `resources/sql`: creación de la base de datos y datos de ejemplo.
