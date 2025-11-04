
import java.util.Scanner;
public class Ejercicio2 {




public static void main(String[] args) {
    
Scanner scanner =new Scanner(System.in);

        System.out.println("Introduce el total de la factura: ");
        double total = scanner.nextDouble();

        System.out.println("Introduce el porcentaje de impuesto (%): ");
        double impuesto = scanner.nextDouble();

        double totalFinal = calcularFactura(total, impuesto);

        System.out.println("El total final de la factura es: " + totalFinal);

        scanner.close();
    }

    // FUNCION con 2 parámetros
    public static double calcularFactura(double total, double impuestoPorcentaje) {
        double impuesto = total * (impuestoPorcentaje / 100);
        return total + impuesto;
    }
}



    

