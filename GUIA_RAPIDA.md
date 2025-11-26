# 🚀 Guía Rápida - CRUD de Productos

## ⚙️ Configuración en IntelliJ IDEA

### Paso 1: Abrir el Proyecto
1. Abre **IntelliJ IDEA**
2. Click en **File → Open**
3. Navega a `C:\Users\Predator\IdeaProjects\crud`
4. Click en **OK**
5. Cuando pregunte, selecciona "Trust Project"

### Paso 2: Configurar como Proyecto Maven
1. Click derecho en `pom.xml`
2. Selecciona **Maven → Reload project**
3. Espera a que cargue (verás la ventana "Maven" en la parte inferior)

### Paso 3: Marcar Carpetas
1. Click derecho en `src/main/java` → **Mark Directory as → Sources Root**
2. Click derecho en `src/main/resources` → **Mark Directory as → Resources Root**

### Paso 4: Ejecutar
1. Click derecho en `src/main/java/com/crud/Main.java`
2. Selecciona **Run 'Main.main()'** (o presiona Shift + F10)

---

## 📂 Estructura de Carpetas Creada

```
crud/
├── src/main/java/com/crud/
│   ├── Main.java                    ← Punto de entrada
│   ├── models/
│   │   ├── Entity.java             ← Clase base (genérica)
│   │   └── Product.java            ← Entidad de Producto
│   ├── services/
│   │   ├── IRepository.java        ← Interfaz genérica CRUD
│   │   ├── FileRepository.java     ← Implementación genérica
│   │   └── ProductService.java     ← Lógica de negocio
│   ├── ui/
│   │   └── ConsoleUI.java          ← Menú interactivo
│   └── utils/
│       └── InputValidator.java     ← Validación de entrada
├── src/main/resources/             ← Recursos (vacío ahora)
├── data/                           ← Se crea automáticamente
│   └── products.dat                ← Archivo con datos
├── pom.xml                         ← Configuración Maven
├── README.md                       ← Documentación completa
└── GUIA_RAPIDA.md                  ← Este archivo
```

---

## 🎯 Características Implementadas

### ✅ Genéricos
- `IRepository<T, ID>` - Interfaz genérica para cualquier tipo de entidad
- `FileRepository<T extends Serializable, ID>` - Implementación genérica
- Permite agregar nuevas entidades sin duplicar código

### ✅ Serialización
- Los datos se guardan automáticamente en `data/products.dat`
- Persisten entre ejecuciones
- Basado en `ObjectInputStream` y `ObjectOutputStream`

### ✅ Optimizaciones
- `ConcurrentHashMap` para thread-safety
- Try-with-resources para manejo de recursos
- Validación robusta de entrada
- Separación clara de responsabilidades

---

## 📋 Menú de la Consola

```
╔════════════════════════════════════════════════════════════╗
║        📦 CRUD DE PRODUCTOS - MENÚ PRINCIPAL 📦            ║
╚════════════════════════════════════════════════════════════╝

   [1] ➕ Crear nuevo producto
   [2] 👁️  Ver todos los productos
   [3] 🔍 Buscar producto por ID
   [4] 📝 Actualizar producto
   [5] 🗑️  Eliminar producto
   [6] 🔎 Búsqueda avanzada
   [7] 📊 Reportes
   [0] ❌ Salir
```

### Ejemplo de Uso

**Crear un producto:**
```
Opción: 1
Nombre del producto: Laptop
Descripción: Laptop gaming 15"
Precio: 1299.99
Cantidad en stock: 5

✅ Producto creado exitosamente!
ID: 1 | Nombre: Laptop | Descripción: Laptop gaming 15" | Precio: $1299.99 | Cantidad: 5
```

**Ver todos:**
```
Opción: 2

Total de productos: 1

  • ID: 1 | Nombre: Laptop | Descripción: Laptop gaming 15" | Precio: $1299.99 | Cantidad: 5
```

**Buscar por nombre:**
```
Opción: 6
Opción: 1
Ingrese el nombre a buscar: Laptop

✅ Se encontraron 1 producto(s):

  • ID: 1 | Nombre: Laptop | Descripción: Laptop gaming 15" | Precio: $1299.99 | Cantidad: 5
```

**Ver reportes:**
```
Opción: 7

   📦 Total de productos: 1
   💵 Valor total del inventario: $6499.95

   💎 Producto más caro:
      ID: 1 | Nombre: Laptop | Descripción: Laptop gaming 15" | Precio: $1299.99 | Cantidad: 5

   📈 Producto con más stock:
      ID: 1 | Nombre: Laptop | Descripción: Laptop gaming 15" | Precio: $1299.99 | Cantidad: 5
```

---

## 📝 Archivos y su Contenido

### 1. **Main.java** (Punto de entrada)
- Clase principal que inicia la aplicación
- Crea una instancia de `ConsoleUI` y llama a `start()`

### 2. **Entity.java** (Clase base genérica)
- Clase abstracta que implementa `Serializable`
- Todos los modelos heredan de esta
- Contiene el ID común a todas las entidades

### 3. **Product.java** (Modelo de Producto)
- Extiende `Entity`
- Campos: name, description, price, quantity
- Método `toString()` para visualización en consola

### 4. **IRepository.java** (Interfaz genérica)
```java
public interface IRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    T update(T entity);
    boolean deleteById(ID id);
    long count();
    boolean existsById(ID id);
}
```

### 5. **FileRepository.java** (Implementación genérica)
- Maneja persistencia en archivos
- Métodos adicionales: `findAllSorted()`, `findAllFiltered()`
- Thread-safe con `ConcurrentHashMap`

### 6. **ProductService.java** (Lógica de negocio)
```java
public class ProductService {
    public Product createProduct(String name, String description, double price, int quantity)
    public Optional<Product> getProductById(Long id)
    public List<Product> getAllProducts()
    public Product updateProduct(Long id, String name, ...)
    public boolean deleteProduct(Long id)
    public List<Product> searchByName(String name)
    public List<Product> searchByPriceRange(double min, double max)
    public double getTotalInventoryValue()
    // ... más métodos
}
```

### 7. **InputValidator.java** (Utilería de entrada)
```java
public static int readInt(String prompt)
public static long readLong(String prompt)
public static double readDouble(String prompt)
public static String readString(String prompt)
public static boolean readConfirmation(String prompt)
public static void clearScreen()
```

### 8. **ConsoleUI.java** (Interfaz de usuario)
- Menú interactivo principal
- Métodos para cada operación CRUD
- Búsqueda avanzada y reportes

---

## 🔧 Compilación Alternativa (Línea de Comandos)

Si prefieres compilar desde terminal:

```bash
# Navega a la carpeta del proyecto
cd C:\Users\Predator\IdeaProjects\crud

# Limpiar y compilar
mvn clean compile

# Empaquetar
mvn package

# Ejecutar
java -cp target/crud-productos-1.0.0.jar com.crud.Main
```

---

## 💡 Conceptos Avanzados Utilizados

### Genéricos de Java
```java
// Permite reutilizar el repositorio para cualquier tipo
FileRepository<Product, Long> repo = new FileRepository<>("products");
FileRepository<User, Long> userRepo = new FileRepository<>("users");
```

### Streams y Lambda (Java 8+)
```java
// Buscar todos los productos sobre $100
List<Product> expensive = products.stream()
    .filter(p -> p.getPrice() > 100)
    .collect(Collectors.toList());
```

### Interfaz Optional
```java
// Evita null pointer exceptions
Optional<Product> product = repository.findById(1L);
if (product.isPresent()) {
    System.out.println(product.get());
}
```

### Try-with-resources
```java
// Cierra automáticamente los recursos
try (ObjectOutputStream oos = new ObjectOutputStream(stream)) {
    oos.writeObject(data);
} // Se cierra automáticamente
```

---

## 🚀 Próximos Pasos

### Para extender el proyecto:

1. **Agregar nuevas entidades**: Crea una clase que extienda `Entity`
2. **Crear nuevo servicio**: Implementa los métodos necesarios usando `FileRepository<>`
3. **Agregar opciones al menú**: Modifica `ConsoleUI.java`

### Ejemplo: Agregar categorías

```java
// 1. Crear Entity
public class Category extends Entity {
    private String name;
    private String description;
}

// 2. Crear Service
public class CategoryService {
    private final IRepository<Category, Long> repository;
    // Implementar métodos...
}

// 3. Agregar al menú
// En ConsoleUI.java, agregar nueva opción
```

---

## 📞 Troubleshooting

**Problema**: Maven no se carga
- **Solución**: Click derecho en `pom.xml` → Maven → Reimport Project

**Problema**: La carpeta `src` no se reconoce como código fuente
- **Solución**: Click derecho en `src/main/java` → Mark Directory as → Sources Root

**Problema**: "Cannot find symbol"
- **Solución**: Clean → Build → Invalidate Caches

**Problema**: Los datos no persisten
- **Solución**: Verifica que la carpeta `data/` tenga permisos de escritura

---

**¡Tu CRUD está listo para usar! 🎉**
