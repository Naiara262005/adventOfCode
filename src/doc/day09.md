# DÍA 09: Cinema Screen

## 1. Principio de Responsabilidad Única (SRP)
**Enfoque:** Composición de Predicados y Orquestación.

Encontrar el rectángulo válido más grande implica múltiples restricciones (límites, obstáculos, color). Para evitar un método "monolítico" e inmanejable, se aplicó el **SRP**.

* **Métodos Especialistas:** Se fragmentó la lógica en pequeñas unidades de validación:
    * `isStrictlyInside`: Verifica los límites del lienzo.
    * `hasIntersections`: Detecta colisiones con obstáculos.
    * `isPointInside`: Valida puntos específicos.
* **Orquestación:** El método `isValidRectangle` actúa simplemente como un coordinador que invoca a estos especialistas.
* **Beneficio:** Facilita el **Testing Unitario**, ya que cada regla se puede probar de forma aislada, y permite modificar una restricción sin riesgo de romper las demás.



---

## 2. Inmutabilidad en Geometría
**Enfoque:** Objetos de Valor y Ray Casting.

En geometría computacional, la integridad de las coordenadas es fundamental para la precisión de los cálculos de área.

* **Records (`Tile`, `Edge`):** Se utilizaron `records` para garantizar la **Inmutabilidad**. Un punto o un borde no pueden cambiar sus valores una vez creados, eliminando efectos secundarios inesperados.
* **Semántica de Valor:** Dos puntos con las mismas coordenadas son tratados como el mismo ente, facilitando comparaciones y búsquedas.
* **Algoritmo Ray Casting:** Para determinar si un punto reside dentro de un polígono, se implementó el algoritmo de *Ray Casting* utilizando Streams sobre los bordes. Este enfoque es más seguro y legible que la gestión manual de índices de vértices.



---

## 3. Generación de Pares con Streams
**Enfoque:** Combinatoria Declarativa y Escalabilidad.

La búsqueda del rectángulo óptimo requiere probar todos los pares de puntos posibles, una operación con complejidad $O(N^2)$.

* **Pipeline Declarativo:** En lugar de bucles `for` anidados, se utilizó una estructura de Streams:
  ```java
  IntStream.range(0, size)
           .flatMap(i -> IntStream.range(i + 1, size)
           .mapToObj(j -> new Pair(points[i], points[j])))