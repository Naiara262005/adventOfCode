# DÍA 08: Circuit Network

## 1. Abstracción de Estructuras de Datos
**Enfoque:** Patrón Fachada y Ocultación de Complejidad.

El diseño de la red de circuitos se centró en separar la interfaz pública de la implementación algorítmica.

* **Clase `CircuitNetwork` como Fachada:** El `Solver` solo interactúa con el método público `solvePartOne()`.
* **Implementación Interna (DSU):** Internamente, se utiliza un algoritmo **Union-Find** para gestionar las conexiones.
* **Flexibilidad:** Gracias a esta abstracción, la lógica interna podría sustituirse por un algoritmo de búsqueda (como BFS o DFS) sin que el código cliente sufra ninguna modificación. Se oculta el "cómo" para priorizar el "qué".



---

## 2. Gestión de Memoria: Heap vs. Stack
**Enfoque:** Localidad de Caché y Eficiencia de Recursos.

A pesar de ser un entorno orientado a objetos, se tomó la decisión de utilizar estructuras de datos de bajo nivel para optimizar el rendimiento ante miles de conexiones.

* **Arrays de Primitivos:** Se utilizaron `int[] parent` e `int[] size` en lugar de una clase `Node`.
* **Reducción de Overhead:** Los objetos en Java añaden metadatos (cabeceras) en el Heap que consumen memoria adicional. Al usar primitivos, los datos se mantienen compactos.
* **Localidad de Caché:** Los arrays de primitivos ocupan bloques de memoria contiguos, lo que permite que la CPU acceda a la información mucho más rápido que siguiendo referencias de objetos dispersos en el Heap.
* **Decisión:** Se priorizó el rendimiento y la eficiencia técnica sobre un modelado puramente académico.



---

## 3. Streams para Generación Combinatoria
**Enfoque:** Declaratividad y Fluidez.

Para establecer las conexiones potenciales entre componentes, se evitó la complejidad de los bucles `for` anidados tradicionales.

* **`IntStream` y `flatMap`:** Se emplearon para generar pares de índices $(i, j)$ de forma declarativa.
* **Flujo de Datos:** Este enfoque permite calcular distancias y alimentar el algoritmo Union-Find de manera fluida en un solo pipeline.
* **Robustez:** Elimina la posibilidad de errores de "fuera por uno" (off-by-one) y mejora significativamente la legibilidad del código al expresar la intención matemática de la combinación.

| Técnica | Ventaja Técnica |
| :--- | :--- |
| **Union-Find** | Complejidad casi constante $\alpha(n)$ para conexiones. |
| **Arrays Primitivos** | Menor huella de memoria y mayor velocidad de CPU. |
| **FlatMap** | Código limpio para lógica combinatoria compleja. |

