# DÍA 05: Seeds


## 1. Modelado con `Records`
**Enfoque:** Semántica de Valor y Diseño "Fail Fast".

El manejo de rangos numéricos requiere una estructura de datos sólida que garantice la integridad desde su origen. Se optó por utilizar un `record` de Java para representar `SeedRange`.

* **Semántica de Valor:** Según los fundamentos de la POO, los rangos se tratan como valores intercambiables (dos rangos con el mismo inicio y fin son idénticos).
* **Constructor Compacto:** Se utilizó para validar **invariantes** de negocio. Si se intenta crear un rango donde el inicio es mayor que el fin, el sistema lanza una excepción inmediatamente ("Fail Fast" impide existencia rangos inválidos).
* **Beneficio:** Se garantiza que cualquier objeto `SeedRange` que circule por el sistema es válido por definición.

---

## 2. El Problema de la Escala
**Enfoque:** Algoritmia de Intervalos vs. Fuerza Bruta.

Con millones de semillas, procesar cada número de forma individual habría provocado un `OutOfMemoryError`. La solución fue elevar el nivel de abstracción: **operar con rangos, no con elementos**.

* **Clase `RangeMerger`:** Centraliza la lógica matemática de intervalos, cumpliendo con el **SRP** (Responsabilidad Única). El `Solver` delega la complejidad matemática a este componente.
* **Optimización de Complejidad:**
    1.  **Ordenación:** Se ordenan los rangos inicialmente ($O(N \log N)$).
    2.  **Barrido Lineal:** Se realiza una única pasada para fusionar intervalos solapados ($O(N)$).
* **Resultado:** La complejidad pasó de ser potencialmente exponencial o inmanejable a ser casi lineal, permitiendo procesar volúmenes masivos de datos en milisegundos.



---

## 3. Polimorfismo en Parsing
**Enfoque:** Abstracción y Expresiones Regulares.

El proceso de entrada de datos es complejo debido a los diferentes formatos (rangos vs. IDs sueltos). Se aplicó un enfoque de "Divide y Vencerás".

* **Regex (`Pattern` y `Matcher`):** Se utilizaron expresiones regulares para garantizar una extracción de datos precisa y robusta.
* **Descomposición de Métodos:** Se separó la lógica en métodos privados especializados. Esta granularidad facilita la depuración y mejora la legibilidad del código al separar el "qué" se está leyendo del "cómo" se procesa.
