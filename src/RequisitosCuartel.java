import java.util.Scanner;

public class RequisitosCuartel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();

        System.out.print("Ingrese la altura (en metros, ejemplo 1,75): ");
        double altura = sc.nextDouble();

        if (edad <= 0 || altura <= 0) {
            System.out.println("Error: Los valores deben ser positivos.");
        } else if (edad >= 18 && altura >= 1.60) {
            System.out.println("Cumple los requisitos.");
        } else {
            System.out.println("No cumple los requisitos.");
        }

        sc.close();
    }
}
