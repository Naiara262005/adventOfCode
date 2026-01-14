# DÍA 03: Candidate Numbers
## Patrón Strategy y Algoritmia Eficiente


## 1. Patrón Strategy
**Enfoque:** Bajo Acoplamiento y Modularidad.

Para este reto, la necesidad de intercambiar algoritmos complejos se resolvió mediante el **Patrón Strategy**, permitiendo que el sistema sea extremadamente flexible ante nuevos requerimientos.

* **Interfaz `LineStrategy`:** Define el contrato para los algoritmos de búsqueda.
* **Clase de Utilidad `Strategies`:** Agrupa las implementaciones específicas como `maxPair` y `maxDozen`.
* **Delegación de Lógica:** El `Day03Solver` actúa como un cliente que delega la ejecución.
* **Extensibilidad:** Si surgiera un nuevo requisito (ej. `maxTrio`), solo se requiere crear la estrategia e inyectarla mediante una referencia a método (`Strategies::maxTrio`), cumpliendo con el principio de **Bajo Acoplamiento**.



---

## 2. Análisis del Algoritmo 'MaxDozen'
**Enfoque:** Eficiencia y Poda Lógica (Pruning).

En lugar de recurrir a la fuerza bruta, se diseñó un algoritmo que equilibra la simplicidad con el rendimiento óptimo.

* **Ventana Deslizante:** El algoritmo recorre los datos analizando subgrupos de forma eficiente.
* **Poda Lógica:** Se implementó una condición de parada temprana.
    * *Lógica:* Al buscar el dígito más alto en base 10, si se encuentra un **'9'**, el algoritmo ejecuta un `break` inmediato.
    * *Impacto:* No se gastan ciclos de CPU adicionales buscando un valor que es físicamente imposible de superar.
* **Resultado:** Esta optimización reduce la complejidad media del algoritmo, demostrando un diseño consciente del hardware y los recursos.

---

## 3. Reutilización con DRY (Don't Repeat Yourself)

Para evitar la duplicación de código entre la Parte 1 y la Parte 2, se abstrajo el flujo de trabajo en un método centralizado.

* **Método `executeStrategy`:** Encapsula las tareas repetitivas de:
    1.  Lectura de archivos.
    2.  Limpieza de datos (Sanitización).
    3.  Preparación de Streams.
    4.  Suma de resultados.
* **Ventajas:** Al centralizar el pipeline "Leer -> Limpiar -> Procesar -> Sumar", se reduce la superficie de errores y cualquier mejora en el flujo de lectura beneficia a todas las estrategias por igual.

| Principio Aplicado | Beneficio Directo |
| :--- | :--- |
| **Strategy** | Intercambio de algoritmos en tiempo de ejecución. |
| **Poda Lógica** | Reducción del tiempo de ejecución (CPU). |
| **DRY** | Código más limpio y fácil de mantener. |
