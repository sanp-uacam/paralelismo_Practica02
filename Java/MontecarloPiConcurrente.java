import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LongAdder;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class MontecarloPiConcurrente {

    private static class Simulador implements Runnable {
        private final long muestras;
        private final LongAdder acumulador;

        Simulador(long muestras, LongAdder acumulador) {
            this.muestras = muestras;
            this.acumulador = acumulador;
        }

        @Override
        public void run() {
            ThreadLocalRandom rnd = ThreadLocalRandom.current();
            long locales = 0;
            for (long i = 0; i < muestras; i++) {
                double x = rnd.nextDouble();
                double y = rnd.nextDouble();
                if (x * x + y * y <= 1.0) {
                    locales++;
                }
            }
            acumulador.add(locales);
        }
    }

    public static void main(String[] args) {
        final long totalMuestras = (args.length >= 1) ? Long.parseLong(args[0]) : 1_000_000L;
        final int numHilos = (args.length >= 2) ? Integer.parseInt(args[1]) :
                             Math.max(2, Runtime.getRuntime().availableProcessors());

        long base = totalMuestras / numHilos;
        long resto = totalMuestras % numHilos;

        LongAdder aciertos = new LongAdder();
        ExecutorService pool = Executors.newFixedThreadPool(numHilos);
        List<Runnable> listaTareas = new ArrayList<>();

        for (int i = 0; i < numHilos; i++) {
            long cuota = base + (i < resto ? 1 : 0);
            listaTareas.add(new Simulador(cuota, aciertos));
        }

        for (Runnable r : listaTareas) {
            pool.submit(r);
        }
        pool.shutdown();

        try {
            if (!pool.awaitTermination(5, TimeUnit.MINUTES)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            pool.shutdownNow();
        }

        long dentro = aciertos.sum();
        double piEstimado = 4.0 * dentro / (double) totalMuestras;
        double error = Math.abs(piEstimado - Math.PI);

        System.out.println("Simulación Montecarlo de π (versión concurrente)");
        System.out.println("Muestras totales: " + totalMuestras);
        System.out.println("Hilos usados: " + numHilos);
        System.out.println("Puntos dentro del círculo: " + dentro);
        System.out.println("Valor estimado de π = " + piEstimado);
        System.out.println("Error absoluto = " + error);
    }
}