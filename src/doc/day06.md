# DÍA 06: Math Sheet

## 1. El Reto: Evitar la Duplicación
**Enfoque:** Polimorfismo Paramétrico y Principio DRY.

El desafío principal radicaba en la lectura de datos: la Parte 1 requería un procesamiento por filas y la Parte 2 por columnas. En lugar de duplicar bucles con índices invertidos, se optó por una abstracción de alto nivel.

* **`SheetParser` con `Mode`:** Se implementó un método estático que recibe un enumerado `Mode` (`ROWS` o `COLUMNS`) logrando que parse se comporte de dos forma distintas según el parámetro.
* **Abstracción de Secuencias:** Se generalizó el concepto de "lectura de secuencia de números". Toda la lógica de detección de bloques y manejo de separadores reside en un único lugar.
* **Beneficio:** El código es mantenible y robusto. Si la lógica de detección de números cambia, solo se modifica en un punto, afectando a ambos modos de lectura simultáneamente.



---

## 2. Cohesión en `MathProblem`
**Enfoque:** Alta Cohesión y "Information Expert".

Se evitó el uso de objetos anémicos (contenedores de datos sin lógica). El `record MathProblem` no solo almacena valores, sino que posee la "inteligencia" para procesarlos.

* **Método `compute()`:** Siguiendo el principio de que el objeto que posee los datos debe poseer la lógica (Information Expert), este método reside dentro del `record`.
* **Implementación Funcional:**
    * Se utilizó **Switch Expression** de Java moderno para gestionar los operadores.
    * Para la multiplicación, se empleó `reduce(1, (a, b) -> a * b)`, eliminando la necesidad de acumuladores manuales.
* **Ventaja:** El `Solver` no necesita saber *cómo* calcular un problema; simplemente le pide al objeto que lo haga, manteniendo el conocimiento de negocio centralizado.

---

## 3. Parsing Declarativo
**Enfoque:** Legibilidad y Reducción de Complejidad Accidental.

La detección de columnas vacías suele ser una fuente de errores cuando se usan bucles anidados y banderas (`flags`) booleanas.

* **Uso de `allMatch`:** Se sustituyeron los bucles imperativos por un pipeline de Streams:
  ```java
  lines.stream().allMatch(line -> line.charAt(col) == ' ')