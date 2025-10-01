# Resultados de Simulación Monte Carlo (Secuencial vs Paralelo)

## Configuración de pruebas
- Lenguaje: Java
- Método: Monte Carlo para aproximación de π
- Implementaciones: **Secuencial** y **Paralela (hilos)**
- Tamaños de muestra probados: 1e6, 1e7, 1e8
- Hilos: 2, 4, 8

---

## Resultados Observados

### Caso 1: N = 1,000,000
- **Secuencial**: 0.0106 s  
- **Paralelo (2 hilos)**: 0.0119 s → Speedup = 0.893x, Eficiencia = 44.7%  
- **Paralelo (4 hilos)**: 0.0417 s → Speedup = 0.256x, Eficiencia = 6.4%  
- **Paralelo (8 hilos)**: 0.0089 s → Speedup = 1.195x, Eficiencia = 14.9%  

Con pocas muestras, el overhead de creación/sincronización de hilos hace que el paralelismo sea **más lento**.

---

### Caso 2: N = 10,000,000
- **Secuencial**: 0.0459 s  
- **Paralelo (2 hilos)**: 0.0213 s → Speedup = 2.153x, Eficiencia = 107.6%  
- **Paralelo (4 hilos)**: 0.0136 s → Speedup = 3.388x, Eficiencia = 84.7%  
- **Paralelo (8 hilos)**: 0.0100 s → Speedup = 4.605x, Eficiencia = 57.6%  

A partir de 1e7 muestras, el paralelismo **supera al secuencial claramente**.

---

### Caso 3: N = 100,000,000
- **Secuencial**: 0.4357 s  
- **Paralelo (2 hilos)**: 0.2132 s → Speedup = 2.043x, Eficiencia = 102.2%  
- **Paralelo (4 hilos)**: 0.1120 s → Speedup = 3.892x, Eficiencia = 97.3%  
- **Paralelo (8 hilos)**: 0.0971 s → Speedup = 4.486x, Eficiencia = 56.1%  

Con cargas grandes, el paralelismo escala casi de forma ideal con 4 hilos (eficiencia ≈ 97%).  
Con 8 hilos se gana algo de velocidad, pero baja la eficiencia por **limitaciones de hardware (núcleos físicos vs lógicos)**.

---

## Conclusiones

- **1e6 muestras**: Mejor usar la versión **secuencial** (paralelo introduce overhead).  
- **1e7 muestras**: El paralelismo comienza a ser ventajoso.  
- **1e8 muestras**: **4 hilos** es el punto óptimo, alcanzando casi la eficiencia ideal.  
- El exceso de hilos (más que núcleos físicos disponibles) reduce la eficiencia por **context switching**.

---

Autor: *ALFREDO J CRUZ MISS.*
