import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

public class montecarlo_hilos {
    public static void main(String[] args) throws InterruptedException {
        // Número total de puntos generado aleatoriamente
        long numPoints = ThreadLocalRandom.current().nextLong(1_000_000, 5_000_001);
        int numThreads = 4; // núcleos disponibles

        System.out.println("Simulacion con " + numPoints + " puntos (PARALELO con " + numThreads + " hilos).");

        long startTime = System.nanoTime();

        AtomicLong insideCount = new AtomicLong(0);
        Thread[] threads = new Thread[numThreads];

        long base = numPoints / numThreads;
        int remainder = (int) (numPoints % numThreads);

        // Crear hilos
        for (int i = 0; i < numThreads; i++) {
            long pointsForThread = base + (i < remainder ? 1 : 0);
            threads[i] = new Thread(() -> {
                long localInside = 0;
                ThreadLocalRandom rnd = ThreadLocalRandom.current();
                for (long j = 0; j < pointsForThread; j++) {
                    double x = rnd.nextDouble(-1.0, 1.0);
                    double y = rnd.nextDouble(-1.0, 1.0);
                    if (x * x + y * y <= 1.0) {
                        localInside++;
                    }
                }
                insideCount.addAndGet(localInside);
            });
            threads[i].start();
        }

        // Esperar a que todos terminen
        for (Thread t : threads) {
            t.join();
        }

        long endTime = System.nanoTime();
        long elapsedMillis = (endTime - startTime) / 1_000_000;

        double piEstimate = 4.0 * insideCount.get() / (double) numPoints;
        double realPi = Math.PI;
        double difference = Math.abs(piEstimate - realPi);

        System.out.printf("Valor estimado de Pi : %.12f%n", piEstimate);
        System.out.printf("Valor real de Pi     : %.15f%n", realPi);
        System.out.printf("Diferencia           : %.12f%n", difference);
        System.out.printf("Tiempo paralelo (ms) : %d%n", elapsedMillis);
    }
}
