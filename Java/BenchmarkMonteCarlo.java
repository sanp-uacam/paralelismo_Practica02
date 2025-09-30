package Java;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.List;

public class BenchmarkMonteCarlo {

    // ================== Versión Secuencial ==================
    public static double runSequential(long totalSamples) {
        long insideCircle = 0;
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        long start = System.nanoTime();
        for (long i = 0; i < totalSamples; i++) {
            double x = rnd.nextDouble();
            double y = rnd.nextDouble();
            if (x * x + y * y <= 1.0) {
                insideCircle++;
            }
        }
        long end = System.nanoTime();

        double duration = (end - start) / 1e9;
        double pi = 4.0 * insideCircle / totalSamples;
        System.out.printf("[Secuencial] N=%d Pi≈ %.10f Tiempo= %.6fs%n",
                          totalSamples, pi, duration);
        return duration;
    }

    // ================== Versión Paralela ==================
    static class MonteCarloTask implements Runnable {
        private final long numSamples;
        private final AtomicLong globalCount;

        MonteCarloTask(long numSamples, AtomicLong globalCount) {
            this.numSamples = numSamples;
            this.globalCount = globalCount;
        }

        @Override
        public void run() {
            long localCount = 0;
            ThreadLocalRandom rnd = ThreadLocalRandom.current();

            for (long i = 0; i < numSamples; i++) {
                double x = rnd.nextDouble();
                double y = rnd.nextDouble();
                if (x * x + y * y <= 1.0) {
                    localCount++;
                }
            }
            globalCount.addAndGet(localCount);
        }
    }

    public static double runParallel(long totalSamples, int numThreads) throws InterruptedException {
        AtomicLong globalCount = new AtomicLong(0);
        long samplesPerThread = totalSamples / numThreads;

        List<Thread> threads = new ArrayList<>();
        long start = System.nanoTime();

        for (int i = 0; i < numThreads; i++) {
            Thread t = new Thread(new MonteCarloTask(samplesPerThread, globalCount));
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        long end = System.nanoTime();
        double duration = (end - start) / 1e9;
        double pi = 4.0 * globalCount.get() / totalSamples;
        System.out.printf("[Paralelo %d hilos] N=%d Pi≈ %.10f Tiempo= %.6fs%n",
                          numThreads, totalSamples, pi, duration);
        return duration;
    }

    // ================== MAIN ==================
    public static void main(String[] args) throws InterruptedException {
        long[] sampleSizes = {1_000_000L, 10_000_000L, 100_000_000L};
        int[] threadCounts = {2, 4, 8};

        System.out.println("=== Benchmark Monte Carlo ===\n");

        for (long totalSamples : sampleSizes) {
            System.out.printf("\n=== N = %d ===\n", totalSamples);

            double T_s = runSequential(totalSamples);

            for (int p : threadCounts) {
                double T_p = runParallel(totalSamples, p);

                double speedup = T_s / T_p;
                double efficiency = speedup / p;
                double overhead = p * T_p - T_s;

                System.out.printf("   -> %d hilos | Speedup: %.3fx | Eficiencia: %.2f%% | Overhead: %.6fs%n",
                                  p, speedup, efficiency * 100, overhead);
            }
        }
    }
}
