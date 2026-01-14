# DÍA 02: Password Policy


## 1. El Problema del Cambio de Requisitos
**Enfoque:** Principio de Abierto/Cerrado (OCP).

En el reto del Día 2 la estructura de los datos es constante, pero la lógica de validación cambia radicalmente entre la Parte 1 y la Parte 2.

* **Evitando el Anti-patrón:** Implementar múltiples `if/else` dentro del bucle principal habría acoplado la lectura de datos con la validación, violando el OCP.
* **La Solución:** Se extrajo la validación a una abstracción pura. Al definir una interfaz, el sistema queda **cerrado para modificación** (el flujo principal no cambia) pero **abierto para extensión** (podemos añadir infinitas reglas nuevas).



---

## 2. Implementación Funcional y Polimorfismo
**Enfoque:** Desacoplamiento mediante Inyección de Estrategias.

* **Interfaz Funcional:** Se definió `Day02Validator` extendiendo `Predicate<String>` esto permite aprovechar las interfaces funcionales de Java.
* **Métodos Estáticos Puros:** En la clase `Validators`, las reglas (como `isBalanced` o `isRecursive`) se implementaron como métodos estáticos puros (no guardan estado -> funciones matemáticas).
* **Polimorfismo en el Solver:** El método `sumValid` recibe un validador como parámetro.
    * El `Solver` no conoce los detalles de la regla.
    * Esto desacopla el **qué** (la acción de validar) del **cómo** (la lógica específica de la regla).

---

## 3. Flujo Declarativo con Streams
**Enfoque:** Evaluación Perezosa (Lazy Evaluation) y Eficiencia Temporal.

### Características del Pipeline:
1.  **`flatMap`:** Ideal para descomponer las líneas de entrada en tokens individuales.
2.  **`LongStream.rangeClosed`:** Utilizado para la expansión de rangos (ej. '2-5'). A diferencia de una lista, genera los números **bajo demanda**, ahorrando memoria.
3.  **`filter(validator)`:** Aquí se inyecta la estrategia elegida dinámicamente (test()).
4.  **`sum()`:** Operación terminal que reduce los datos a un resultado único sin generar colecciones intermedias innecesarias en el Heap.

**Lazy Evaluation:**  No se procesa nada hasta que se llama a la operación terminal (`sum`).