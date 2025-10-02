import java.util.Scanner;

public class InventarioPlasticos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del producto plástico: ");
        String producto = sc.nextLine();

        System.out.print("Ingrese el precio unitario: ");
        double precio = sc.nextDouble();

        System.out.print("Ingrese la cantidad en stock: ");
        double cantidad = sc.nextDouble();

        double total = precio * cantidad;

        System.out.println("\n--- Registro de Inventario ---");
        System.out.println("Producto: " + producto);
        System.out.println("Precio unitario: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Valor total de stock: $" + total);

        sc.close();
    }
}
