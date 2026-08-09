# InventarioAPI – AA5-EV03

API REST para el sistema web de gestión de inventarios del proyecto formativo.

## Tecnologías
- Java 11
- Maven
- JAX-RS / Jersey 2.35
- MySQL
- Apache Tomcat 9
- JSON
- Git/GitHub

## Configuración
1. Crear la base de datos ejecutando `BaseDatos/inventario.sql`.
2. Revisar usuario y contraseña en:
   `src/main/java/com/inventario/api/config/DatabaseConnection.java`
3. Ejecutar:
   `mvn clean package`
4. Copiar `target/InventarioAPI.war` a `webapps` de Tomcat.
5. Abrir:
   `http://localhost:8080/InventarioAPI/api/productos`

## Endpoints
- GET `/api/productos`
- GET `/api/productos/{id}`
- POST `/api/productos`
- PUT `/api/productos/{id}`
- DELETE `/api/productos/{id}`

## Ejemplo POST
```json
{
  "nombre": "Harina",
  "descripcion": "Harina de trigo",
  "cantidad": 20,
  "precio": 3500
}
```

## Versionamiento
Se recomienda crear un repositorio GitHub llamado `InventarioAPI-AA5-EV03` y registrar cambios mediante commits.
