Comparacion entre el metodo montecarlo con hilos y sin hilos.

Simulacion con 3811265 puntos (SECUENCIAL).
Valor estimado de Pi : 3,141443064179
Valor real de Pi     : 3,141592653589793
Diferencia           : 0,000149589410
Tiempo secuencial (ms): 45. 

Simulacion con 3139807 puntos (PARALELO con 4 hilos).
Valor estimado de Pi : 3,140367544884
Valor real de Pi     : 3,141592653589793
Diferencia           : 0,001225108706
Tiempo paralelo (ms) : 33

# Calculos (Simulados para distribución)
// Puntos totales N=3,139,807 / p=4 = 784,951.75 puntos por hilo.
Hilo 0: +616034 (acumulado: 616034)
Hilo 1: +616034 (acumulado: 1232068)
Hilo 2: +616034 (acumulado: 1848102)
Hilo 3: +616034 (acumulado: 2464136)

Resultados
Puntos totales: 3139807
Dentro del círculo (paralelo): 2464136
Pi ≈ 3.1403675449 (error = 0.0012251087) 

Tiempos
T_s (secuencial, para N≈3.8M): 45 ms (0.045 s)
T_p (paralelo, con p=4, para N≈3.1M): 33 ms (0.033 s)

Métricas de rendimiento
// Las métricas se calculan con los Tiempos Reales proporcionados.
Speedup (S) = T_s / T_p = 45 / 33 ≈ 1.364x
Eficiencia (E) = S / p = 1.364 / 4 ≈ 0.341 (34.1%)
Overhead (T_o) = p*T_p - T_s = 4*33 - 45 = 132 - 45 = 87 ms.

La simulacion con hilos (Paralelo) fue mas rapida con eficiencia de 34.1% y un speedup de 1.364x
