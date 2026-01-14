# DÍA 11: Reactor Network


## 1. Identidad del Objeto y Grafos
**Enfoque:** Patrón Flyweight e Integridad de Referencias.

En una red donde un mismo nodo puede ser mencionado múltiples veces en el archivo de entrada, gestionar correctamente la **identidad** es vital para no fragmentar el grafo.

* **Mapa de Dispositivos:** Se utilizó un `Map<String, Device>` como registro central.
* **Referencia Única:** Al encontrar el nombre de un reactor, el sistema verifica si ya existe en el mapa. Esto asegura que todas las conexiones apunten a la **única instancia** real en el Heap (un patrón *Flyweight* implícito).
* **Integridad:** Si el estado de un `Device` cambia, el cambio se refleja automáticamente en todas las rutas que pasan por él, manteniendo la consistencia total del grafo.



---

## 2. DFS y Memoización
**Enfoque:** Optimización de Complejidad Algorítmica.

El conteo de caminos en un grafo complejo puede derivar en una explosión combinatoria. Para evitar tiempos de ejecución inmanejables, se aplicó una estrategia de **Programación Dinámica**.

* **DFS (Búsqueda en Profundidad):** El algoritmo explora las ramificaciones del grafo para encontrar rutas al destino.
* **Caché de Caminos:** Se implementó un `Map<String, Long> memo` que almacena el resultado de: *"¿Cuántos caminos existen desde el nodo X hasta el final?"*.
* **Transformación de Complejidad:** Al evitar el recálculo de nodos ya visitados, el problema se transforma de una complejidad **exponencial** a una **lineal** ($O(V+E)$), optimizando drásticamente el uso de CPU.



---

## 3. Composición de Caminos (Parte 2)
**Enfoque:** Modularidad y Principio DRY.

La segunda parte introdujo la restricción de visitar nodos obligatorios. En lugar de alterar la lógica del buscador (DFS), se optó por la **composición de resultados**.

* **Descomposición del Problema:** Se aplicó la lógica matemática de que los caminos de $A$ a $B$ pasando por $C$ son el producto de los caminos de sus sub-tramos.

  $$Total = Caminos(A \to C) \times Caminos(C \to B)$$

* **Reutilización de Código (DRY):** El método `countPathsVisitingBoth` actúa como un orquestador que reutiliza el método base de búsqueda.
* **Diseño Modular:** Esto demuestra cómo piezas de código simples y bien testeadas pueden combinarse para resolver requisitos complejos sin aumentar el acoplamiento ni duplicar lógica.

| Técnica | Propósito Técnico | Resultado |
| :--- | :--- | :--- |
| **Identity Map** | Unicidad de nodos | Grafo consistente y ligero en memoria. |
| **Memoización** | Poda de búsqueda | Ejecución instantánea en grafos densos. |
| **Composición** | Reutilización lógica | Código limpio y fácil de extender. |
