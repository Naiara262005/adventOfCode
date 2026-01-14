# DÍA 01: The Dial

## 1. Arquitectura de la Clase `Dial`
**Enfoque:** Alta Cohesión y Ocultación de Información.

* **Encapsulamiento:** El atributo `position` es `private`. El mundo exterior desconoce si internamente se utiliza un entero, un long o cualquier otra estructura.
* **Aritmética Modular:** La clase gestiona internamente el reinicio de la posición al llegar a 100, protegiendo sus propias **invariantes**.
* **Ley de Demeter:** El `Solver` no manipula los datos del `Dial`; simplemente le envía "mensajes" a través del método `move()`. Esto asegura un acoplamiento mínimo.

---

## 2. Record `Order` y Factory Method
**Enfoque:** Inmutabilidad y Responsabilidad Única (SRP).

Para el manejo de instrucciones, se optó por un `record` de Java.

* **Inmutabilidad:** Al ser un `record`, los datos son inmutables por definición, lo que elimina efectos secundarios durante el procesamiento.
* **Factory Method (`parse`):** Se implementó un método estático dentro de la clase para transformar el String de entrada en un objeto `Order`.
* **Ventaja:** Se libera al `Main` o al `Solver` de la lógica de parsing. La clase `Order` es la única responsable de saber cómo interpretarse a sí misma.

---

## 3. Streams y Gestión de Memoria (Parte 2)
**Enfoque:** Eficiencia en el Stack vs. Heap.

El reto técnico de la Parte 2 fue la explosión en el número de pasos. La decisión crítica fue evitar el **Autoboxing** para no saturar la memoria.

### Comparativa de Procesamiento

| Característica | `Stream<Integer>` (Evitado) | `IntStream` (Implementado) |
| :--- | :--- | :--- |
| **Ubicación** | Heap (Objetos pesados) | Stack (Valores primitivos) |
| **Memoria** | Cabecera + Datos (~16-24 bytes) | Primitivo puro (4 bytes) |
| **Garbage Collector** | Alta presión (Crea millones de objetos) | Impacto nulo |
| **Rendimiento** | Degradación por gestión de memoria | Procesamiento cercano al metal |

