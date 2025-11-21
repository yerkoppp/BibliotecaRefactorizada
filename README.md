# 📚 Sistema de Gestión de Biblioteca (Java Core Backend)

<div align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/Pattern-Facade-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Architecture-Clean-green?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Completed-success?style=for-the-badge" />
</div>

---

## 📋 Descripción del Proyecto

Este proyecto es un **Sistema de Gestión de Bibliotecas** robusto y modular desarrollado en **Java puro**. Fue diseñado con un enfoque en la **arquitectura limpia**, la escalabilidad y la eficiencia en el manejo de datos.

A diferencia de los sistemas básicos, esta aplicación implementa el **Patrón de Diseño Facade** para desacoplar la lógica de negocio de la interfaz de usuario, utiliza la **Java Streams API** para la generación eficiente de reportes y cuenta con validaciones de datos reales (algoritmo Módulo 11 para RUT chileno).

El sistema permite administrar múltiples sucursales, transferir inventario, gestionar préstamos con fechas de vencimiento y generar estadísticas en tiempo real.

---

## 🚀 Características Principales

### 🏢 Gestión Multi-Sucursal
* Administración centralizada de múltiples sedes.
* **Transferencia de inventario:** Movimiento de libros entre sucursales con validación de stock.
* Afiliación de usuarios a sucursales específicas.

### 📚 Control de Inventario Avanzado
* Búsqueda de libros por múltiples criterios: Título, Autor, ISBN, Año, Género y Sucursal.
* Control de disponibilidad en tiempo real.
* Manejo de colecciones utilizando `HashMap` para búsquedas de complejidad O(1).

### 👥 Gestión de Usuarios & Validación
* **Validación de RUT Chileno:** Implementación propia del algoritmo **Módulo 11** para verificar la autenticidad de los identificadores.
* Control de límite de préstamos activos por usuario.
* Historial de préstamos y estado de cuenta.

### 🔄 Sistema de Préstamos Inteligente
* Flujo completo: Préstamo -> Devolución -> Historial.
* Cálculo automático de fechas de vencimiento (`LocalDate`).
* Detección de préstamos vencidos y extensiones de plazo.

### 📊 Reportes y Analítica (Java Streams)
Generación de insights utilizando programación funcional:
* Ranking de libros más prestados por sucursal.
* Top usuarios activos.
* Monitoreo de préstamos vencidos y estadísticas globales.

---

## 🛠️ Arquitectura y Aspectos Técnicos

El proyecto sigue una estructura modular para facilitar el mantenimiento y las pruebas:

### 1. Patrón Facade (`GestorBiblioteca`)
Actúa como un controlador central que simplifica la interfaz para la capa de presentación (`SistemaBiblioteca`), delegando tareas a gestores especializados.

### 2. Separación de Responsabilidades (SRP)
Cada clase tiene un propósito único:
* `GestorLibro`, `GestorUsuario`, `GestorPrestamo`: Lógica de negocio específica.
* `GestorReportes`: Lógica de lectura y agregación de datos (sin efectos secundarios).
* `ValidadorRUT`: Utilidad estática pura.

### 3. Estructuras de Datos
* **HashMap:** Utilizado para indexar Usuarios (por RUT) y Libros (por ISBN) para accesos instantáneos.
* **ArrayList:** Utilizado para listas secuenciales y filtrados.

### 4. Java Moderno
Uso intensivo de **Java Streams API** en `GestorReportes` para filtrar, mapear y reducir colecciones de datos de manera declarativa y legible.

---

## 📂 Estructura del Proyecto

```text
gestion/
├── DatosDePrueba.java      # Mock Data para inicializar el sistema
├── GestorBiblioteca.java   # [Facade] Punto de entrada a la lógica
├── GestorLibro.java        # Lógica de inventario y búsquedas
├── GestorPrestamo.java     # Lógica de flujo de préstamos
├── GestorReportes.java     # Estadísticas con Streams
├── GestorSucursal.java     # Administración de sedes
├── GestorUsuario.java      # CRUD de usuarios
├── Libro.java              # Modelo de datos
├── Menu.java               # Interfaz de consola (UI)
├── Prestamo.java           # Modelo de relación
├── SistemaBiblioteca.java  # [Main] Loop principal de la aplicación
├── Sucursal.java           # Modelo de datos
├── Usuario.java            # Modelo de datos
└── ValidadorRUT.java       # Utilidad de validación (Módulo 11)
```

## 💻 Instalación y Ejecución

### Prerrequisitos
* **Java Development Kit (JDK) 8** o superior instalado.
* Git (opcional, para clonar).

### Pasos para ejecutar

1.  **Clonar o descargar el repositorio:**
    ```bash
    git clone [https://github.com/yerkoppp/library-management-system.git](https://github.com/yerkoppp/library-management-system.git)
    cd library-management-system
    ```
    *(Si descargas el ZIP, extráelo y abre la terminal en la carpeta raíz del proyecto).*

2.  **Compilar el código:**
    Como el proyecto utiliza el paquete `gestion`, debes compilar desde la carpeta raíz:
    ```bash
    javac gestion/*.java
    ```

3.  **Ejecutar la aplicación:**
    Inicia la clase principal `SistemaBiblioteca` haciendo referencia al paquete:
    ```bash
    java gestion.SistemaBiblioteca
    ```

---

## 🧪 Datos de Prueba (Mock Data)

Para facilitar la demostración y el testing sin necesidad de ingresar datos manualmente, el sistema incluye una clase `DatosDePrueba` que carga automáticamente al iniciar:

* **5 Sucursales:** Central, Sur, Norte, Oriente y Poniente.
* **Inventario:** Más de 20 libros clásicos y best-sellers (ej. *Cien años de soledad*, *Harry Potter*, *1984*).
* **Usuarios:** Perfiles pre-creados con diferentes estados (algunos con préstamos al día, otros morosos).
* **Historial:** Registros de préstamos pasados y activos para probar los reportes de inmediato.

---

## 👤 Autor

**Yerko Osorio**
* Android Developer
* [LinkedIn](https://linkedin.com/in/yerko-osorio-cabrera/)
* [Portafolio Web](https://yerkoppp.github.io/portfolio/)

---

<div align="center">
  <sub>Desarrollado como proyecto de arquitectura de software para demostración de portafolio profesional.</sub>
</div>