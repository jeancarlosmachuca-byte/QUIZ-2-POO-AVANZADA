import java.util.ArrayList;
import java.util.Scanner;

// Clase Producto
class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

// Clase base Cliente
class Cliente {
    String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public double obtenerDescuento() {
        return 0.0; // Cliente normal sin descuento
    }
}

// Subclase ClienteVIP (herencia y polimorfismo)
class ClienteVIP extends Cliente {
    public ClienteVIP(String nombre) {
        super(nombre);
    }

    @Override
    public double obtenerDescuento() {
        return 0.15; // 15% de descuento
    }
}

public class Tienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> productos = new ArrayList<>();

        System.out.println("=== SISTEMA DE COMPRAS ===");
        System.out.print("Ingrese el nombre del cliente: ");
        String nombreCliente = sc.nextLine();

        System.out.print("¿El cliente es VIP? (s/n): ");
        String esVIP = sc.nextLine();

        Cliente cliente;
        if (esVIP.equalsIgnoreCase("s")) {
            cliente = new ClienteVIP(nombreCliente);
        } else {
            cliente = new Cliente(nombreCliente);
        }

        System.out.print("¿Cuántos productos desea registrar?: ");
        int n = sc.nextInt();
        sc.nextLine(); // limpiar el buffer

        for (int i = 0; i < n; i++) {
            System.out.println("\nProducto #" + (i + 1));
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Precio: ");
            double precio = sc.nextDouble();
            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();
            sc.nextLine(); // limpiar el buffer

            productos.add(new Producto(nombre, precio, cantidad));
        }

        double total = calcularTotal(productos, cliente);

        System.out.println("\n==============================");
        System.out.println("Cliente: " + cliente.nombre);
        System.out.println("Tipo: " + (cliente instanceof ClienteVIP ? "VIP" : "Normal"));
        System.out.println("Total a pagar: $" + total);
        System.out.println("==============================");

        sc.close();
    }

    // Operación: calcular total de compra con descuento
    public static double calcularTotal(ArrayList<Producto> productos, Cliente cliente) {
        double subtotal = 0;
        for (Producto p : productos) {
            subtotal += p.precio * p.cantidad;
        }
        double descuento = subtotal * cliente.obtenerDescuento();
        return subtotal - descuento;
    }
}
