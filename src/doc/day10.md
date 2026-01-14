# DÍA 10: The Machine


## 1. Recursividad y Riesgo de Stack Overflow
**Enfoque:** Programación Dinámica y Gestión de Memoria.

El problema de este día presenta una estructura de búsqueda en árbol que crece de forma exponencial. Una recursión ingenua agotaría rápidamente el espacio asignado en la pila de llamadas.

* **El Riesgo:** Cada llamada recursiva añade un marco (*frame*) al **Stack**. En árboles de gran profundidad, esto deriva inevitablemente en un `StackOverflowError`.
* **La Solución (Memoización):** Se implementó un `Map<List<BigInteger>, Long>` para almacenar los resultados de subproblemas ya resueltos.
* **Compromiso Técnico:** Se realiza un intercambio estratégico: se consume más memoria en el **Heap** (donde reside el mapa) para ahorrar ciclos de CPU y proteger el **Stack**. Al reutilizar resultados, se poda el árbol de búsqueda de forma masiva.



---

## 2. Clase Estática `MathLib`
**Enfoque:** Funciones Puras y Definición de Clases.

Para la lógica de cálculo, se decidió separar las responsabilidades matemáticas de la lógica de orquestación del reto.

* **Métodos Estáticos:** Las operaciones matemáticas se definieron como `static` dentro de `MathLib`.
* **Justificación:** Al ser funciones puras (el resultado depende únicamente de los parámetros de entrada y no tienen estado interno), no existe necesidad de instanciar un objeto.
* **Semántica:** Mejora la legibilidad del código siguiendo el estándar de librerías nativas de Java (como `java.lang.Math`), permitiendo llamadas directas y limpias: `MathLib.solve(...)`.

---

## 3. Optimización Bitwise
**Enfoque:** Eficiencia de Registro y Reducción de Objetos.

En la Parte 1, la representación del estado del sistema (botones/interruptores) era crítica para el rendimiento.

* **Máscaras de Bits:** Se utilizó un `long` para representar el estado mediante operaciones de desplazamiento y máscaras (`1L << i`).
* **Comparativa de Eficiencia:** * **Lista/Set:** Cada elemento es un objeto en el Heap con referencias y metadatos.
    * **Bitwise:** Todo el estado cabe en un único registro de CPU (64 bits).
* **Impacto:** Las operaciones de lectura y modificación de bits son órdenes de magnitud más rápidas que manipular colecciones, eliminando la sobrecarga del Garbage Collector y maximizando la velocidad de ejecución.

| Técnica | Ventaja Técnica | Espacio de Memoria |
| :--- | :--- | :--- |
| **Memoización** | Evita el recálculo exponencial | Variable (Heap) |
| **Métodos Estáticos** | Acceso global y sin estado | Mínimo (Metaspace) |
| **Bitwise** | Velocidad de registro de CPU | 8 bytes (Stack/Heap) |

