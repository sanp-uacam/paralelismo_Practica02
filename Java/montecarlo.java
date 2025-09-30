import java.util.concurrent.ThreadLocalRandom;

public class montecarlo {
    public static void main(String[] args) {
        // Número total de puntos generado aleatoriamente
        long numPoints = ThreadLocalRandom.current().nextLong(1_000_000, 5_000_001);

        System.out.println("Simulacion con " + numPoints + " puntos (SECUENCIAL).");

        long startTime = System.nanoTime();

        long inside = 0;
        for (long i = 0; i < numPoints; i++) {
            double x = ThreadLocalRandom.current().nextDouble(-1.0, 1.0);
            double y = ThreadLocalRandom.current().nextDouble(-1.0, 1.0);
            if (x * x + y * y <= 1.0) {
                inside++;
            }
        }

        long endTime = System.nanoTime();
        long elapsedMillis = (endTime - startTime) / 1_000_000;

        double piEstimate = 4.0 * inside / numPoints;
        double realPi = Math.PI;
        double difference = Math.abs(piEstimate - realPi);

        System.out.printf("Valor estimado de Pi : %.12f%n", piEstimate);
        System.out.printf("Valor real de Pi     : %.15f%n", realPi);
        System.out.printf("Diferencia           : %.12f%n", difference);
        System.out.printf("Tiempo secuencial (ms): %d%n", elapsedMillis);
    }
}
