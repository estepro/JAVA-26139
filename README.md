# Preentrega - Sistema de Gestión de Artículos y Categorías
### Curso de Java Backend - Comisión 26139 (Talento Tech)

Este proyecto consiste en una aplicación de consola desarrollada en Java SE que permite registrar, listar, buscar, modificar y eliminar artículos y categorías de productos. El sistema implementa las bases de la Programación Orientada a Objetos (POO), abstracciones genéricas y un sistema seguro de excepciones.

---

## Información del Proyecto

* **Desarrollador:** Esteban Provoste Molina
* **Curso:** Java Backend (Talento Tech)
* **Comisión:** 26139
* **Objetivo:** Diseñar una estructura robusta en Java que gestione artículos y categorías en memoria, aplicando buenas prácticas de diseño de software y principios SOLID.

---

## Tecnologías Utilizadas

* **Lenguaje:** Java SE (Standard Edition)
* **Colecciones:** Uso de `ArrayList` dinámicos para el almacenamiento en memoria.
* **Paradigma:** Programación Orientada a Objetos (POO):
  * **Encapsulamiento:** Atributos privados con accesores getters/setters y validaciones de rango.
  * **Herencia y Polimorfismo:** Modelado de tipos específicos de artículos compartiendo una base común.
  * **Interfaces:** Desacoplamiento a través de contratos (`Calculable` e `Identificable`).
  * **Genéricos:** Creación de un repositorio de datos genérico reutilizable.
* **Control de Excepciones:** Definición de excepciones de negocio personalizadas y control de errores en tiempo de ejecución.

---

## Requerimientos Técnicos Implementados

1. **Interfaces**
   * `Identificable`: Obliga a las entidades a poseer un código identificador entero (`getCodigo()`).
   * `Calculable`: Define el contrato para obtener el precio final del artículo (`calcularPrecioFinal()`).

2. **Modelos**
   * `Categoria`: Representa la clasificación de los artículos (id, nombre, descripción).
   * `Articulo`: Clase abstracta base que asocia un objeto de tipo `Categoria`.
   * `ArticuloElectronico`: Subclase con regla de negocio polimórfica (aplica un **recargo del 10%** si la garantía en meses supera los 12).
   * `ArticuloAlimenticio`: Subclase con regla de negocio polimórfica (aplica un **descuento del 15%** si quedan 5 días o menos para el vencimiento).

3. **Repositorio Genérico**
   * `Repositorio<T extends Identificable>`: Abstracción genérica con operaciones CRUD en memoria (`agregar`, `eliminar`, `buscarPorCodigo`, `listar`).

4. **Excepciones de Negocio**
   * `NombreDuplicadoException`: Lanzada si se intenta crear una categoría con un nombre existente.
   * `ElementoNoEncontradoException`: Lanzada si se consulta o manipula un ID no existente de artículo o categoría.
   * `NumberFormatException`: Atrapada en la lectura segura del menú para evitar caídas de ejecución por entrada de texto inválido.

5. **Regla de Integridad Referencial**
   * No se permite la eliminación de una categoría si existe al menos un artículo asociado a ella.

---

## Cómo Ejecutar la Aplicación

### Opción 1: Desde la Consola (Línea de Comandos)

1. Abre una terminal en la raíz del proyecto.
2. Compila todos los archivos fuente de Java:
   ```bash
   javac -d bin src/com/techlab/articulo/**/*.java src/com/techlab/articulo/*.java
   ```
3. Ejecuta la clase principal `App`:
   ```bash
   java -cp bin com.techlab.articulo.App
   ```

### Opción 2: Desde VS Code

La carpeta de configuraciones `.vscode` ya está incluida en este espacio. Para depurar o ejecutar:
1. Abre el proyecto en VS Code.
2. Dirígete a la pestaña **Run and Debug** (o presiona `Ctrl + Shift + D`).
3. Selecciona la opción **Ejecutar App** y presiona **F5** o haz clic en el botón de reproducción (Play).
