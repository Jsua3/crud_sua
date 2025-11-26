# 📦 CRUD de Productos con Persistencia en Archivos

Un sistema CRUD (Create, Read, Update, Delete) robusto y optimizado para la terminal, implementado en Java con persistencia de datos mediante serialización de objetos.

## ✨ Características

- ✅ **CRUD Completo**: Crear, leer, actualizar y eliminar productos
- 📁 **Persistencia en Archivos**: Los datos se guardan automáticamente en archivos serializados
- 🧬 **Diseño Genérico**: Utiliza genéricos de Java para máxima reutilización de código
- 🎯 **Interfaz Intuitiva**: Menú interactivo en la consola
- 🔍 **Búsqueda Avanzada**: Buscar por nombre, rango de precio, y más
- 📊 **Reportes**: Estadísticas del inventario
- 🛡️ **Validación de Datos**: Entrada validada del usuario

## 📁 Estructura del Proyecto

```
crud/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/crud/
│       │       ├── Main.java                    # Punto de entrada
│       │       ├── models/
│       │       │   ├── Entity.java             # Clase base para entidades
│       │       │   └── Product.java            # Modelo de Producto
│       │       ├── services/
│       │       │   ├── IRepository.java        # Interfaz genérica CRUD
│       │       │   ├── FileRepository.java     # Implementación con archivos
│       │       │   └── ProductService.java     # Lógica de negocio
│       │       ├── ui/
│       │       │   └── ConsoleUI.java          # Interfaz de consola
│       │       └── utils/
│       │           └── InputValidator.java     # Validación de entrada
│       └── resources/
├── data/                                        # Carpeta de datos (se crea automáticamente)
│   └── products.dat                             # Archivo serializado
├── pom.xml                                      # Configuración Maven
└── README.md                                    # Este archivo
```

## 🚀 Configuración en IntelliJ IDEA

### Opción 1: El proyecto ya está creado

Si ya tienes el proyecto abierto en IntelliJ:

1. **Abre el proyecto**:
   - Archivo → Abrir → Selecciona la carpeta `crud`
   - IntelliJ detectará automáticamente que es un proyecto Maven

2. **Carga las dependencias de Maven**:
   - Click derecho en `pom.xml` → Maven → Recargar proyecto
   - O en el panel Maven (lateral derecho) → Recargar

3. **Marca las carpetas**:
   - Click derecho en `src/main/java` → Mark Directory as → Sources Root
   - Click derecho en `src/main/resources` → Mark Directory as → Resources Root

4. **Ejecuta el proyecto**:
   - Click derecho en `Main.java` → Run

### Opción 2: Crear desde cero

1. **Crea un nuevo proyecto Maven**:
   - Archivo → Nuevo → Proyecto
   - Selecciona "Maven"
   - GroupId: `com.crud`
   - ArtifactId: `crud-productos`
   - Version: `1.0.0`
   - Completa el asistente

2. **Copia los archivos** del repositorio a las carpetas correspondientes

3. **Ejecuta Maven**:
   - Panel Maven (derecha) → crud-productos → Ciclo de vida → clean → install

## 💻 Compilación y Ejecución

### Con Maven:
```bash
# Limpiar y compilar
mvn clean compile

# Empaquetar
mvn package

# Ejecutar
java -cp target/crud-productos-1.0.0.jar com.crud.Main
```

### Con IntelliJ:
1. Click derecho en `Main.java`
2. Selecciona "Run 'Main.main()'"

## 📖 Uso de la Aplicación

### Menú Principal

```
📦 CRUD DE PRODUCTOS - MENÚ PRINCIPAL 📦

   [1] ➕ Crear nuevo producto
   [2] 👁️  Ver todos los productos
   [3] 🔍 Buscar producto por ID
   [4] 📝 Actualizar producto
   [5] 🗑️  Eliminar producto
   [6] 🔎 Búsqueda avanzada
   [7] 📊 Reportes
   [0] ❌ Salir
```

### Operaciones Disponibles

#### 1. Crear Producto
Ingresa:
- Nombre del producto
- Descripción (opcional)
- Precio ($)
- Cantidad en stock

#### 2. Ver Todos los Productos
Muestra una lista completa de todos los productos registrados.

#### 3. Buscar por ID
Ingresa el ID del producto para ver sus detalles.

#### 4. Actualizar Producto
Busca el producto por ID y actualiza cualquiera de sus campos. Deja en blanco para no cambiar.

#### 5. Eliminar Producto
Busca el producto por ID y lo elimina después de una confirmación.

#### 6. Búsqueda Avanzada
- **Por nombre**: Búsqueda parcial (case-insensitive)
- **Por rango de precio**: Define precio mínimo y máximo

#### 7. Reportes
- Total de productos
- Valor total del inventario
- Producto más caro
- Producto con más stock

## 🧬 Conceptos de Programación Utilizados

### Genéricos
El código utiliza genéricos para máxima flexibilidad:

```java
public interface IRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    // ...
}

public class FileRepository<T extends Serializable, ID> implements IRepository<T, ID> {
    // Implementación genérica
}
```

### Serialización
Los objetos se serializan automáticamente a archivos `.dat`:

```java
private void saveToFile() {
    try (ObjectOutputStream oos = new ObjectOutputStream(
            Files.newOutputStream(filePath))) {
        oos.writeObject(new HashMap<>(cache));
    }
}
```

### Streams y Lambdas
Uso de Streams y expresiones lambda para operaciones:

```java
public List<Product> searchByName(String name) {
    return repository.findAllFiltered(p ->
        p.getName().toLowerCase().contains(name.toLowerCase())
    );
}
```

### Patrones de Diseño

- **Repository Pattern**: Abstracción del acceso a datos
- **Service Pattern**: Lógica de negocio separada
- **MVC**: Separación entre modelo, vista (UI) y lógica

## 📊 Estructura de Datos

### Clase Entity (Abstracta)
```java
public abstract class Entity implements Serializable {
    private Long id;
    // Métodos comunes
}
```

### Clase Product
```java
public class Product extends Entity {
    private String name;
    private String description;
    private double price;
    private int quantity;
}
```

## 🔄 Flujo de Datos

1. **Usuario → ConsoleUI**: Entrada en la consola
2. **ConsoleUI → ProductService**: Procesamiento de lógica
3. **ProductService → FileRepository**: Acceso a datos
4. **FileRepository ↔ Archivo .dat**: Persistencia

## 💾 Almacenamiento de Datos

Los datos se guardan en: `data/products.dat`

Este archivo contiene todos los productos serializados y se actualiza automáticamente con cada operación.

## 🛠️ Extensiones Posibles

1. **Agregar más entidades**: Crea una clase que extienda `Entity` y un servicio correspondiente
2. **Base de datos**: Reemplaza `FileRepository` con una implementación que use JDBC/JPA
3. **API REST**: Agrega un servidor web con Spring Boot
4. **Interfaz Gráfica**: Crea una GUI con JavaFX o Swing
5. **Exportación**: Agrega funcionalidad para exportar a CSV/Excel

## 📝 Notas Importantes

- Los datos persisten entre ejecuciones
- La aplicación crea automáticamente la carpeta `data/` si no existe
- Los IDs se asignan automáticamente
- No hay dependencias externas (usa solo Java estándar)

## 🧑‍💻 Optimizaciones Realizadas

- ✅ Uso de `ConcurrentHashMap` para thread-safety
- ✅ Try-with-resources para manejo automático de recursos
- ✅ Validación de entrada robusta
- ✅ Manejo de excepciones apropiadoCalculation
- ✅ Separación de responsabilidades
- ✅ Código reutilizable mediante genéricos
- ✅ Interfaz intuitiva y amigable

## 📄 Licencia

Proyecto educativo - Libre de usar y modificar

---

¡Disfruta usando tu CRUD! 🚀
