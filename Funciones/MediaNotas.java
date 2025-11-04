import java.util.Scanner;

public class MediaNotas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        double sumatorio = 0; 

        for (int i = 1; i <= 7; i++) {
            System.out.println("Introduce la nota " + i + ": ");
            sumatorio += entrada.nextDouble();
        }

        System.out.println("La media es: " + calculaMedia(sumatorio, 7));

        entrada.close();
    }

    // función con 2 parámetros
    public static double calculaMedia(double suma, int numNotas) {

        if (numNotas > 0) {
            return suma / numNotas;
        } else {
            return -1; // error
        }
    }
}
