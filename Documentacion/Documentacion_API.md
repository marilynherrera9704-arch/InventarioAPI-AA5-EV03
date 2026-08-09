# DOCUMENTACIÓN DE API – INVENTARIOWEB

## 1. Introducción
La API REST permite que el frontend del sistema InventarioWeb se comunique con la base de datos mediante servicios HTTP. La arquitectura separa la interfaz de usuario de la lógica de acceso a datos.

## 2. Objetivo
Implementar servicios REST para consultar, registrar, actualizar y eliminar productos del sistema de gestión de inventarios.

## 3. URL base
`http://localhost:8080/InventarioAPI/api`

## 4. Servicios

### 4.1 Listar productos
**Método:** GET  
**Endpoint:** `/productos`  
**Respuesta:** 200 OK

Ejemplo:
```json
[
  {
    "id": 1,
    "nombre": "Harina",
    "descripcion": "Harina de trigo",
    "cantidad": 20,
    "precio": 3500
  }
]
```

### 4.2 Consultar producto
**Método:** GET  
**Endpoint:** `/productos/{id}`  
**Respuesta:** 200 OK o 404 Not Found.

### 4.3 Registrar producto
**Método:** POST  
**Endpoint:** `/productos`  
**Content-Type:** `application/json`

Entrada:
```json
{
  "nombre": "Azúcar",
  "descripcion": "Azúcar blanca",
  "cantidad": 15,
  "precio": 4200
}
```
**Respuesta:** 201 Created.

### 4.4 Actualizar producto
**Método:** PUT  
**Endpoint:** `/productos/{id}`  
**Respuesta:** 200 OK o 404 Not Found.

### 4.5 Eliminar producto
**Método:** DELETE  
**Endpoint:** `/productos/{id}`  
**Respuesta:** 200 OK o 404 Not Found.

## 5. Códigos HTTP
- 200: operación exitosa.
- 201: recurso creado.
- 400: datos enviados incorrectamente.
- 404: recurso no encontrado.
- 500: error interno o de conexión.

## 6. Seguridad y buenas prácticas
- Utilizar consultas preparadas para evitar inyección SQL.
- No almacenar contraseñas en texto plano.
- Validar datos recibidos.
- No publicar credenciales reales en GitHub.
- Mantener archivos de configuración sensibles fuera del repositorio.

## 7. Pruebas
Los servicios pueden probarse con Postman, Insomnia o mediante el navegador para solicitudes GET.

## 8. Arquitectura
Frontend → API REST → DAO/JDBC → MySQL.
