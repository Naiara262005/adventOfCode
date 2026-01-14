# DÍA 07: Tachyon Beams


## 1. Factory Method y Validación
**Enfoque:** Creación Segura y Diseño por Contrato.

La construcción del `TachyonManifold` (el tablero de simulación) es un proceso propenso a errores debido a la transformación de datos crudos (`Strings`) a una estructura matricial.

* **Patrón Factory Method:** Se implementó `TachyonManifold.from(lines)`. Al hacer el constructor **privado**, se impide la creación accidental de instancias incompletas o mal formadas.
* **Encapsulamiento de la Transformación:** El método estático utiliza un pipeline de Streams para validar y mapear los caracteres.
* **Garantía de Invariantes:** Este enfoque asegura que el objeto nace cumpliendo todas las precondiciones (dimensiones correctas, caracteres válidos), respetando el **Diseño por Contrato**.



---

## 2. Simulador Funcional (Sin Bucles)
**Enfoque:** Inmutabilidad y Reducción de Estado.

En lugar de una simulación tradicional con bucles `while` y variables globales, se rediseñó el `BeamSimulator` bajo un paradigma funcional puro.

* **Simulación como Reducción:** Se utilizó `IntStream.range(...).reduce()` para avanzar el tiempo.
    * **T -> T+1:** La simulación toma el estado actual del universo y devuelve un nuevo estado transformado.
    * **Determinismo:** Al no haber efectos secundarios, la simulación es predecible y fácil de testear.
* **Paralelismo:** Al eliminar el estado compartido, el sistema es teóricamente apto para paralelización masiva.



---

## 3. Modelado de Bifurcaciones con `flatMap`
**Enfoque:** Gestión de Relaciones Uno-a-Muchos.

El mayor desafío lógico ocurre cuando un haz golpea un divisor (`^`) y se bifurca. El uso de lógica condicional (`if/else`) suele derivar en código "espagueti" difícil de mantener.

* **Abstracción con `flatMap`:** Se utilizó para "aplanar" la ramificación de los rayos.
    * **Entrada:** Un rayo impacta.
    * **Salida:** Un `Stream` de dos rayos nuevos.
* **Física de Partículas Elegante:** El método `getDisplacements(type).map(...)` expresa las leyes físicas de forma declarativa.
* **Simplificación del Dominio:** `flatMap` permite que el motor de simulación trate igual a un rayo que sigue recto que a uno que se divide, simplificando drásticamente el flujo de control.

| Concepto | Implementación Tradicional | Implementación Funcional |
| :--- | :--- | :--- |
| **Estado** | Variables globales mutables | Estados inmutables en reducción |
| **Control** | Bucles `while` / `for` | `IntStream` / `reduce` |
| **Bifurcación** | `if (divisor) { spawnNew() }` | `flatMap(ray -> streamDeRayos)` |

