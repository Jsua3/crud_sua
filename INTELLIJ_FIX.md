# 🔧 IntelliJ IDEA - Soluciones Rápidas

Si ves errores de compilación en IntelliJ IDEA, sigue estos pasos:

---

## 🚨 **Si ves "Cannot find symbol" o "Package xxx not found"**

### Paso 1: Marca las carpetas correctamente
1. En la ventana de proyecto (izquierda), ubica `src`
2. **Click derecho en `src/main/java`** → Mark Directory as → **Sources Root**
3. **Click derecho en `src/main/resources`** → Mark Directory as → **Resources Root**
4. Espera unos segundos

### Paso 2: Sincroniza Maven
1. **Click derecho en `pom.xml`** (raíz del proyecto)
2. Selecciona **Maven → Reload project**
3. Verás un ícono de carga en la esquina inferior derecha
4. Espera a que termine

### Paso 3: Limpia y reconstruye
1. **Build → Clean Project**
2. **Build → Rebuild Project**
3. Espera a que termine

---

## 💥 **Si IntelliJ sigue mostrando errores**

### Opción 1: Invalidar cachés (Lo más efectivo)

1. **File → Invalidate Caches and Restart**
2. Selecciona **Invalidate and Restart**
3. **¡IMPORTANTE!** Cierra todos los archivos abiertos primero
4. IntelliJ se reinicia automáticamente
5. Cuando se abre nuevamente, espera a que termine la indexación

### Opción 2: Abrir el proyecto de nuevo

1. **File → Close Project**
2. **File → Open** (o Recent Projects)
3. Navega a `C:\Users\Predator\IdeaProjects\crud`
4. Click en **Open**
5. Espera a que Maven cargue

### Opción 3: Sincronización manual de Maven

1. **View → Tool Windows → Maven** (o click en Maven en la derecha)
2. Expande **crud-productos → Lifecycle**
3. **Click derecho en `clean`** → Run
4. Espera a que termine
5. **Click derecho en `compile`** → Run
6. Espera a que termine

---

## ✅ **Verificación Final**

Cuando todo esté correcto, deberías ver:

- ✅ Carpeta `src/main/java` con fondo azul/verde
- ✅ No hay líneas rojas onduladas bajo los imports
- ✅ No hay "Cannot resolve symbol" en las clases
- ✅ Maven panel no muestra errores

---

## 🎯 **Para Ejecutar la Aplicación**

Cuando los errores desaparezcan:

### Opción 1: Click derecho en Main.java
1. **Click derecho en `Main.java`**
2. Selecciona **Run 'Main.main()'**
3. ¡La aplicación inicia!

### Opción 2: Usar el menú Run
1. **Run → Run 'Main'**
2. O presiona **Shift + F10**

### Opción 3: Crear configuración de ejecución
1. **Run → Edit Configurations**
2. **Click en + (Add New)**
3. Selecciona **Application**
4. Main class: `com.crud.Main`
5. **OK**
6. **Run → Run 'Main'**

---

## 📋 **Checklist de Solución**

Sigue en este orden:

- [ ] 1. Marca `src/main/java` como Sources Root
- [ ] 2. Marca `src/main/resources` como Resources Root
- [ ] 3. Reload Maven project (click derecho en pom.xml)
- [ ] 4. Espera a que Maven termine de cargar (observa barra inferior)
- [ ] 5. Build → Clean Project
- [ ] 6. Build → Rebuild Project
- [ ] 7. Espera a que termine la indexación (ícono inferior derecho)
- [ ] 8. Si aún hay errores: File → Invalidate Caches and Restart
- [ ] 9. Click derecho en Main.java → Run 'Main.main()'

---

## 🆘 **Si Nada Funciona**

### Opción Nuclear: Reinicia IntelliJ

1. **Cierra IntelliJ completamente**
2. **Abre el Administrador de archivos**
3. Navega a `C:\Users\Predator\AppData\Local\JetBrains\IntelliJIdea*\`
4. **Elimina la carpeta `caches`** (si existe)
5. **Reabre IntelliJ**
6. Abre el proyecto nuevamente

### Alternativa: Usar desde línea de comandos

Si IntelliJ no compila, compila desde terminal:

```bash
# Navega a la carpeta del proyecto
cd C:\Users\Predator\IdeaProjects\crud

# Limpia y compila
mvn clean compile

# Si hay errores, muestra detalles
mvn clean compile -X
```

---

## 📞 **Problemas Específicos**

### "Cannot find symbol: class Product"
**Solución:**
- [ ] Marca `src/main/java` como Sources Root
- [ ] Reload Maven
- [ ] Rebuild Project

### "package com.crud.models does not exist"
**Solución:**
- [ ] Verifica que la carpeta existe: `src/main/java/com/crud/models/`
- [ ] Verifica que `Product.java` existe en esa carpeta
- [ ] Reload Maven
- [ ] Invalidate Caches

### "The project is not configured with Maven support"
**Solución:**
- [ ] Click derecho en `pom.xml`
- [ ] Selecciona **Add Framework Support → Maven**
- [ ] Reload Maven

### "Java 11 not found" o error de version
**Solución:**
- [ ] File → Project Structure
- [ ] Project → SDK
- [ ] Selecciona Java 11 o superior (debe estar instalado)
- [ ] Click OK

---

## 💡 **Consejos Útiles**

1. **Presiona Ctrl + F9** para compilar rápidamente
2. **Presiona Shift + F10** para compilar y ejecutar
3. **Presiona Ctrl + Shift + F10** para ejecutar con argumentos
4. Los errores rojos desaparecen cuando compilas exitosamente
5. Las líneas amarillas son warnings (puedes ignorarlas)

---

## ✨ **Después de Compilar Exitosamente**

El menú de la aplicación debería verse así:

```
🚀 Iniciando CRUD de Productos...

╔════════════════════════════════════════════════════════════╗
║        📦 CRUD DE PRODUCTOS - MENÚ PRINCIPAL 📦            ║
╚════════════════════════════════════════════════════════════╝

   [1] ➕ Crear nuevo producto
   [2] 👁️  Ver todos los productos
   ...
```

¡Si lo ves, significa que todo está correctamente configurado! 🎉

---

**¡Éxito con tu CRUD! 🚀**
