import java.util.concurrent.ThreadLocalRandom;

public class MontecarloPiBasico {

    public static void main(String[] args) {
        // Número de muestras configurable por argumento, default = 1,000,000
        final long totalMuestras = (args.length > 0) ? Long.parseLong(args[0]) : 1_000_000L;

        long exitos = 0L;
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        long contador = 0;
        while (contador < totalMuestras) {
            double x = rnd.nextDouble(); 
            double y = rnd.nextDouble(); 
            if (x * x + y * y <= 1.0) {
                exitos++;
            }
            contador++;
        }

        double piEstimado = 4.0 * exitos / (double) totalMuestras;
        double error = Math.abs(piEstimado - Math.PI);

        System.out.println("Simulación Montecarlo de π (versión básica)");
        System.out.println("Muestras totales: " + totalMuestras);
        System.out.println("Puntos dentro del círculo: " + exitos);
        System.out.println("Valor estimado de π = " + piEstimado);
        System.out.println("Error absoluto = " + error);
    }
}