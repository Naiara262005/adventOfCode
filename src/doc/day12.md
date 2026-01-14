# DÍA 12: Gift Packing
## Backtracking y Pragmatismo Técnico

Este documento analiza la resolución de un problema de optimización combinatoria (empaquetado), destacando la gestión manual del estado para maximizar el rendimiento y la selección crítica de herramientas de parsing.

---

## 1. Algoritmo de Backtracking
**Enfoque:** Resolución de problemas NP-Completo.

El empaquetado de piezas es un problema clásico de complejidad exponencial donde la exploración de todas las combinaciones posibles es necesaria.

* **Motor de Búsqueda:** Se encapsuló la lógica en la clase `PackingEngine`. El `Solver` actúa como cliente, entregando los datos y recibiendo la solución óptima.
* **Estrategia Recursiva:** Se implementó un método `solve` que sigue el flujo:
    1.  **Intentar:** Colocar una pieza en una posición válida.
    2.  **Avanzar:** Llamar recursivamente para la siguiente pieza.
    3.  **Retroceder:** Si se alcanza un estado inválido, se deshace el movimiento (backtrack) para probar una nueva rama.



---

## 2. Pragmatismo: Mutabilidad vs. Inmutabilidad
**Enfoque:** Compromiso de Ingeniería entre Memoria y Rendimiento.

En este escenario, el diseño ideal chocó con las limitaciones físicas de la memoria (RAM). Se aplicó una estrategia híbrida:

* **Tablero Mutable:** Clonar una matriz `boolean[][]` en cada nivel de una recursión profunda saturaría el Heap y dispararía el Garbage Collector. Se optó por un tablero único que se modifica y restaura manualmente (`place(..., true)` y `place(..., false)`).
* **Piezas Inmutables (`GiftShape`):** Para evitar efectos secundarios, las formas de los regalos son inmutables. Operaciones como la rotación generan un nuevo objeto.
* **Resultado:** Se logró un equilibrio donde el estado pesado (el tablero) es eficiente, mientras que la lógica de negocio (las piezas) permanece segura y predecible.

---

## 3. Parsing Híbrido
**Enfoque:** Claridad sobre Modernidad.

A diferencia de días anteriores, se rechazó el uso de Java Streams para la lectura del archivo debido a su formato dependiente del contexto.

* **Máquina de Estados Simple:** Se utilizó un bucle imperativo tradicional para procesar primero las formas y luego las regiones.
* **Justificación:** Un Stream en este contexto habría sido excesivamente complejo, frágil y difícil de depurar.
* **Principio de Intuición:** La elección demuestra madurez técnica al priorizar la **robustez y legibilidad** del código sobre el uso forzado de características modernas cuando no aportan valor real.

| Componente | Estrategia | Justificación Técnica |
| :--- | :--- | :--- |
| **Algoritmo** | Backtracking | Necesario para problemas de optimización NP-Completo. |
| **Estado del Tablero** | Mutable | Evita `OutOfMemoryError` por clonación excesiva. |
| **Parsing** | Imperativo | Mayor claridad en formatos multisección y complejos. |