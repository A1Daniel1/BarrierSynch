# Informe de Laboratorio - Sincronización por Barrera

**Estudiante:** Daniel Alexander Ahumada León

---

## Análisis de Problemas Identificados

En la versión original del programa, el cálculo del promedio de los tiempos de ejecución presentaba varias inconsistencias:

1.  **Colisión de Semillas en Random:** Los hilos creaban instancias de `Random` usando `System.currentTimeMillis()`. Debido a la velocidad de creación de hilos, muchos compartían la misma semilla, resultando en periodos de espera idénticos.
2.  **División Entera:** El promedio se calculaba como `long / int`, lo que provocaba un truncamiento decimal, perdiendo precisión en el resultado final.
3.  **Ruido en la Medición:** El uso intensivo de `System.out.println` dentro del bloque medido introducía un retraso adicional por la sincronización intrínseca de la consola, inflando los tiempos.

---

## Implementación de la Estrategia de Sincronización

Se aplicó una **Sincronización por Barrera** utilizando la clase `java.util.concurrent.CountDownLatch`.

### Cambios Realizados:

-   **Main Thread (Barrera):** Se inicializó un `CountDownLatch` con el número total de hilos. El hilo principal ahora ejecuta `latch.await()`, lo que lo pone en estado de espera (bloqueado) hasta que todos los hilos trabajadores completen su tarea.
-   **Worker Threads (HiloProc):** Cada hilo recibe la referencia al latch y, al finalizar su ejecución (en un bloque `finally` para garantizar seguridad), llama a `latch.countDown()`.
-   **Cálculo de Promedio:** El cálculo se movió explícitamente después de la barrera `await()`, asegurando que todos los hilos hayan terminado. Además, se realizó un cast a `double` para mantener la precisión decimal.
-   **Mejora en Aleatoriedad:** Se modificó la semilla de `Random` para incluir el ID del hilo, evitando que hilos creados simultáneamente tengan el mismo comportamiento.

### Ejecución y Verificación:

Para compilar y ejecutar el proyecto:

```bash
javac -d bin src/edu/eci/arsw/samples/*.java
java -cp bin edu.eci.arsw.samples.Main
```

**Resultado:** El programa ahora espera correctamente a que todos los hilos terminen antes de imprimir un promedio preciso y con decimales, reflejando fielmente el comportamiento de la sincronización por barrera.
