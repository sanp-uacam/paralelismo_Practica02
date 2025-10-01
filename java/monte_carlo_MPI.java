import java.util.Random;

public class monte_carlo_MPI {

    // Clase interna que representa el trabajo de cada hilo
    static class Worker extends Thread {
        private int samples;
        private int localCount = 0;
        private int threadId;
        private long tiempoEjecucionNano; // Guardar tiempo de ejecución del hilo

        public Worker(int samples, int threadId) {
            this.samples = samples;
            this.threadId = threadId;
        }

        @Override
        public void run() {
            Random random = new Random(threadId); 
            long startTime = System.nanoTime();   

            for (int i = 0; i < samples; i++) {
                double x = random.nextDouble();
                double y = random.nextDouble();
                if (x * x + y * y <= 1.0) {
                    localCount++;
                }
            }

            long endTime = System.nanoTime();      
            tiempoEjecucionNano = endTime - startTime;

            System.out.println("Hilo " + threadId + ": calculó " + localCount + " puntos. Tiempo: " 
                               + (tiempoEjecucionNano / 1_000_000.0) + " ms");
        }

        public int getLocalCount() {
            return localCount;
        }

        public long getTiempoEjecucionNano() {
            return tiempoEjecucionNano;
        }
    }

    public static void main(String[] args) {
        int totalSamples = 1_000_000;
        int numThreads = 4; // se puede cambiar el número de hilos
        int samplesPerThread = totalSamples / numThreads;

        Worker[] workers = new Worker[numThreads];

        // Crear y lanzar los hilos
        for (int i = 0; i < numThreads; i++) {
            workers[i] = new Worker(samplesPerThread, i);
            workers[i].start();
        }

        
        int globalCount = 0;
        long tiempoTotalNano = 0;
        for (int i = 0; i < numThreads; i++) {
            try {
                workers[i].join();
                globalCount += workers[i].getLocalCount();
                tiempoTotalNano += workers[i].getTiempoEjecucionNano();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Calcular resultado final
        double piApprox = (4.0 * globalCount) / totalSamples;

        System.out.println("\nNúmero total de puntos: " + totalSamples);
        System.out.println("Puntos dentro del círculo: " + globalCount);
        System.out.println("Aproximación de pi: " + piApprox);
        System.out.println("Error: " + Math.abs(piApprox - Math.PI));
        System.out.println("Tiempo total aproximado sumando hilos: " + (tiempoTotalNano / 1_000_000_000.0) + " s");
    }
}
