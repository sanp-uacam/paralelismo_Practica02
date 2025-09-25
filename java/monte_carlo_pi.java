import java.util.Random;

public class monte_carlo_pi {

    public static void main(String[] args) {
        // Llamamos al método que calcula Pi
        calcularPi(1_000_000);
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
}
