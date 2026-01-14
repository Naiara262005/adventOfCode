# Núcleo del Sistema (Package core)

## Filosofía de Diseño
El paquete `core` es la definición de las reglas arquitectónicas del sistema. Se basa en el **Diseño por Contrato** y la **Abstracción**.

### 1. Interfaz `Solver`: El Contrato Polimórfico
- **Decisión:** Definir una interfaz estricta que todos los días deben implementar.
- **Justificación Teórica:** - **Mínimo Compromiso:** la interfaz muestra solo lo necesario. El cliente (`Main`) no conoce la implementación interna, solo el contrato (`solvePartOne`, `solvePartTwo`).
    - **Polimorfismo de Inclusión:** Permite tratar objetos heterogéneos (un solver de grafos y uno matemático) de manera uniforme, es la base para que sea extensible.

### 2. Interfaz `InputSource`: Inversión de Dependencias (DIP)
- **Decisión:** Desacoplar la lógica de negocio del sistema de archivos (DIP: Principio Inversión de Dependecias).
- **Justificación Teórica:** - **Modularidad y Acoplamiento (Ruptura de dependencias):** Los solvers no dependen de `java.io.File`, sino de una abstracción.
    - **Gestión de Memoria (Lazy Loading):** En `FileSource`, utilizo `Files.lines()`. A diferencia de cargar todo en una lista, el Stream permite **Evaluación Perezosa**, las líneas se leen en el disco y se consume uno a uno bajo demanda.

### 3. `CandidateNumber`: Encapsular cadenas numéricas en un objeto de valor"
- **Justificación:** Eleva el nivel semántico del código. La lógica de validación ("¿es numérico?", "¿longitud par?") reside en el objeto (**Alta Cohesión**), centralizando la lógica y cumpliendo el principio **DRY**.


## Punto de Entrada (`Main`): Orquestación SOLID

### A. Control de Complejidad
* **Complejidad Ciclomática:** Eliminación de estructuras `switch-case` o `if-else` anidados.
* **Mapeo de Estrategias:** Uso de un `Map<Integer, SolverFactory>` que reduce el flujo de control a una búsqueda de tiempo constante.

### B. Aplicación de Principios SOLID
* **Open/Closed (OCP):** Sistema cerrado a modificación pero abierto a extensión. Se añaden nuevos días registrando su factoría sin alterar el código del orquestador.
* **Single Responsibility (SRP):** El `Main` delega la creación a las factorías y la ejecución a los solvers, limitándose a la configuración y telemetría (tiempos de ejecución).
* **Command Pattern Implícito:** Uso de referencias a métodos (`DayXXSolver::create`) para tratar la instanciación como comandos ejecutables.

---

## Patrones Transversales y Optimización

### A. Factory Method Estático (`create` / `from`)
* **Control de Instanciación:** Al hacer constructores privados, prohíbo el uso descontrolado de new.
* **Semántica Expresiva:** Los nombres de los métodos aportan claridad sobre el origen de los datos (ej: `fromLines`).

### B. Records e Inmutabilidad
* **Value Objects:** Uso de `records` para entidades donde la identidad no importa (coordenadas, rangos).
* **Thread-Safety:** La inmutabilidad intrínseca permite el procesamiento seguro en entornos multihilo (`parallelStream`) sin riesgos de mutación de estado compartido.

### C. Paradigma Declarativo (Streams)
* **Abstracción de Iteración:** La iteración se delega a la JVM, permitiendo optimizaciones como la fusión de bucles.
* **Legibilidad:** El código describe la intención (filtrado, mapeo, reducción) en lugar del procedimiento manual.