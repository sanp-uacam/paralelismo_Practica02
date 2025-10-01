import java.util.Random;

public class monte_carlo_pi {

    public static void main(String[] args) {
        int totalPuntos = 1_000_000;

       
        double piAprox = medirTiempo(() -> calcularPi(totalPuntos));
    }

    public static void calcularPi(int puntos_creados) {
        Random random = new Random();
        int countDentro = 0;

        for (int i = 0; i < puntos_creados; i++) {
            double x = random.nextDouble(); // entre 0 y 1
            double y = random.nextDouble(); // entre 0 y 1

            if (x * x + y * y <= 1.0) {
                countDentro++;
            }
        }

        double piAprox = (4.0 * countDentro) / puntos_creados;

        System.out.println("\nNúmero total de puntos: " + puntos_creados);
        System.out.println("Puntos dentro del círculo: " + countDentro);
        System.out.println("Aproximación de pi: " + piAprox);
        System.out.println("Error: " + Math.abs(piAprox - Math.PI));
    }

   
    public static double medirTiempo(Runnable metodo) {
        long startTime = System.nanoTime();
        metodo.run();                        
        long endTime = System.nanoTime();   

        double duracionSegundos = (endTime - startTime) / 1_000_000_000.0;
        System.out.println("Tiempo de ejecución: " + duracionSegundos + " segundos");

        return duracionSegundos;
    }
}
