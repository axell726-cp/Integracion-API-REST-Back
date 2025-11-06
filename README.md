# Spring Boot API REST - Gestión de Productos

API REST desarrollada en Spring Boot para la gestión de productos (crear, listar, editar y eliminar). Utiliza MySQL como base de datos, JPA/Hibernate para persistencia y está preparada para ser consumida por aplicaciones frontend como Flutter, React, Angular, etc.

## 🎨 Características

- **API REST completa** con operaciones CRUD para productos
- **Spring Boot 3.5.7** con Java 17
- **JPA/Hibernate** para persistencia de datos
- **MySQL** como base de datos
- **Lombok** para reducir código boilerplate
- **Validaciones** integradas
- **CORS habilitado** para consumo desde cualquier origen
- **Arquitectura limpia** con separación de responsabilidades

---

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── bck/prod/pe/bckprod/
│   │       ├── BckprodApplication.java           # Clase principal de Spring Boot
│   │       ├── controller/
│   │       │   └── ProductController.java       # Controlador REST para productos
│   │       ├── entity/
│   │       │   └── Product.java                 # Entidad JPA del producto
│   │       └── repository/
│   │           └── ProductRepository.java       # Repositorio JPA
│   └── resources/
│       ├── application.properties               # Configuración de la aplicación
│       ├── static/                             # Recursos estáticos
└── test/
    └── java/
        └── bck/prod/pe/bckprod/
            └── BckprodApplicationTests.java     # Tests de la aplicación
```

---

## 🔧 Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **Spring Web**
- **MySQL Connector**
- **Lombok**
- **Maven** (gestión de dependencias)

---

## 📋 API Endpoints

La API expone los siguientes endpoints para gestionar productos:

| Método | Endpoint              | Descripción                 | Cuerpo de la petición |
| ------ | --------------------- | --------------------------- | --------------------- |
| GET    | `/api/productos`      | Obtener todos los productos | -                     |
| POST   | `/api/productos`      | Crear nuevo producto        | `{"nombre": "string", "precio": number}` |
| PUT    | `/api/productos/{id}` | Actualizar producto         | `{"nombre": "string", "precio": number}` |
| DELETE | `/api/productos/{id}` | Eliminar producto           | -                     |

### Ejemplos de uso:

#### Obtener todos los productos
```bash
GET http://localhost:8080/api/productos
```

#### Crear un producto
```bash
POST http://localhost:8080/api/productos
Content-Type: application/json

{
    "nombre": "Laptop Gaming",
    "precio": 1200.50
}
```

#### Actualizar un producto
```bash
PUT http://localhost:8080/api/productos/1
Content-Type: application/json

{
    "nombre": "Laptop Gaming Pro",
    "precio": 1500.00
}
```

#### Eliminar un producto
```bash
DELETE http://localhost:8080/api/productos/1
```

---

## 🗄️ Configuración de Base de Datos

### Configuración actual (`application.properties`):
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tienda
spring.datasource.username=root
spring.datasource.password=1234567
spring.jpa.hibernate.ddl-auto=update
```

### Crear la base de datos:
```sql
CREATE DATABASE tienda;
```

La tabla `product` se creará automáticamente gracias a la configuración `hibernate.ddl-auto=update`.

---

## 🛠️ Instalación y Ejecución

### Prerrequisitos:
- Java 17 o superior
- MySQL 8.0 o superior
- Maven 3.6 o superior

### Pasos de instalación:

1. **Clonar el repositorio**:
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd bckprod
   ```

2. **Configurar la base de datos**:
   - Crear la base de datos `tienda` en MySQL
   - Ajustar las credenciales en `application.properties` si es necesario

3. **Instalar dependencias**:
   ```bash
   mvn clean install
   ```

4. **Ejecutar la aplicación**:
   ```bash
   mvn spring-boot:run
   ```
   
   O usando el wrapper:
   ```bash
   ./mvnw spring-boot:run    # Linux/Mac
   mvnw.cmd spring-boot:run  # Windows
   ```

5. **Verificar que funciona**:
   ```bash
   curl http://localhost:8080/api/productos
   ```

---

## 🌐 CORS

La API tiene CORS habilitado con `@CrossOrigin(origins = "*")`, permitiendo el acceso desde cualquier origen. En producción, es recomendable especificar los dominios permitidos:

```java
@CrossOrigin(origins = "https://mi-frontend.com")
```

---

## 📊 Modelo de Datos

### Entidad Product:
```java
{
    "id": Long,         // ID único (generado automáticamente)
    "nombre": String,   // Nombre del producto
    "precio": Double    // Precio del producto
}
```

---

## 🧪 Testing

Ejecutar las pruebas:
```bash
mvn test
```

---

## 📦 Construcción para Producción

1. **Generar JAR**:
   ```bash
   mvn clean package
   ```

2. **Ejecutar JAR**:
   ```bash
   java -jar target/bckprod-0.0.1-SNAPSHOT.jar
   ```

---

## 🔄 Integración con Frontend

Esta API está diseñada para ser consumida por aplicaciones frontend. Ejemplo de uso desde Flutter:

```dart
// Obtener productos
final response = await http.get(Uri.parse('http://localhost:8080/api/productos'));

// Crear producto
final response = await http.post(
  Uri.parse('http://localhost:8080/api/productos'),
  headers: {'Content-Type': 'application/json'},
  body: jsonEncode({'nombre': 'Producto', 'precio': 100.0}),
);
```

---

## 👨‍💻 Autor

Axell Cardenas