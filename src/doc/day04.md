# DÍA 04: The Grid

## 1. Principio "Tell, Don't Ask"
**Enfoque:** Cohesión y Ley de Demeter.

Un diseño deficiente suele exponer las estructuras internas (como un `char[][]`), permitiendo que agentes externos realicen cálculos que deberían ser internos. En este diseño se evitó esa práctica.

* **Encapsulamiento:** El `Solver` no extrae los datos del `Grid` para procesarlos. En su lugar, le da una orden: `grid.countNeighbors(r, c)`.
* **Cohesión:** La lógica para gestionar los límites del array y la vecindad de las celdas reside exclusivamente en el `Grid`.
* **Beneficio:** El `Solver` se mantiene simple y enfocado solo en la orquestación, mientras que el `Grid` protege su estructura interna.



---

## 2. Seguridad y Diseño por Contrato
**Enfoque:** Robustez y Prevención de Excepciones.

Para garantizar que el sistema sea resistente a errores de desbordamiento o datos corruptos, se implementaron mecanismos de control de acceso.

* **Inmutabilidad de Referencia:** El array `data` se define como `private final`. Además, el constructor realiza una copia de los datos de entrada para evitar que cambios externos afecten al estado interno.
* **Acceso Centralizado:** Se implementó el método `isRollAt(r, c)`. Cualquier consulta de coordenadas debe pasar por este filtro (encapsulando así la validación dentro del Grid).
* **Contrato Interno:** El método valida los límites y, en lugar de lanzar una excepción `IndexOutOfBounds`, devuelve un valor neutro (`false` o `0`). Esto garantiza que el sistema nunca se detenga por accesos inválidos.

---

## 3. Simulación y Estados (Juego de la Vida)
**Enfoque:** Consistencia de Datos en Procesos de Mutación.

En la Parte 2, el reto principal fue la simulación de estados. Modificar el tablero mientras se analiza provocaría un "efecto dominó" que invalidaría los cálculos de los vecinos restantes.

### Estrategia de Dos Fases:
Para mantener la consistencia en cada iteración, se aplicó un flujo de trabajo segregado:

1.  **Fase de Lectura (Análisis):** Se identifican todos los candidatos a ser modificados o eliminados y se almacenan en una estructura temporal (ej. una lista `toRemove`).
2.  **Fase de Escritura (Actualización):** Una vez finalizado el análisis de todo el tablero, se ejecutan los cambios de forma atómica llamando a `grid.removeRoll()`.
