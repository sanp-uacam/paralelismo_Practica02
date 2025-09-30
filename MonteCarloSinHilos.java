//CARBALLO PADILLA CRISTIAN GIOVANY - 73042
import java.util.SplittableRandom;

public class MonteCarloSinHilos {

    public static void main(String[] args) {
        long totalSamples = 1_000_000L;      // Número total de puntos
        long seed = System.nanoTime();    

        if (args.length >= 1) {
            totalSamples = Long.parseLong(args[0]);
        }
        if (args.length >= 2) {
            seed = Long.parseLong(args[1]);
        }

        SplittableRandom random = new SplittableRandom(seed);

        long t0 = System.nanoTime(); // inicio tiempo secuencial
        long insideCircle = 0;

        // Generar puntos aleatorios y verificar si caen dentro del círculo
        for (long i = 0; i < totalSamples; i++) {
            double x = random.nextDouble(); // [0,1)
            double y = random.nextDouble(); // [0,1)
            if (x * x + y * y <= 1.0) {
                insideCircle++;
            }
        }

        double piApprox = (4.0 * insideCircle) / totalSamples;
        double Ts = (System.nanoTime() - t0) / 1_000_000.0; // tiempo secuencial 

        double porcentajeDentro = (insideCircle * 100.0) / totalSamples;
        double errorAbs = Math.abs(piApprox - 3.1415926535);
        double muestrasPorSegundo = totalSamples / (Ts / 1000.0);

        System.out.printf("%nNúmero total de puntos: %d%n", totalSamples);
        System.out.printf("Puntos dentro del círculo: %d%n", insideCircle);
        System.out.printf("Aproximación de pi: %.10f%n", piApprox);
        System.out.printf("Error: %.10f%n", errorAbs);
        System.out.printf("Porcentaje dentro del círculo: %.2f%%%n", porcentajeDentro);

        System.out.println("\nResultados Secuencial");
        System.out.printf("Tiempo secuencial (Ts): %.3f ms%n", Ts);
        System.out.printf("Rendimiento: %.2f m/s", muestrasPorSegundo);
    }
}