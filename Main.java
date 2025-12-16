import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestionProducto gestion = new GestionProducto();

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("1. Agregar");
            System.out.println("2. Mostrar");
            System.out.println("3. Buscar");
            System.out.println("4. Eliminar");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {

                System.out.print("Id: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Precio: ");
                double precio = sc.nextDouble();

                System.out.print("Stock: ");
                int stock = sc.nextInt();

                Producto p = new Producto(id, nombre, precio, stock);
                gestion.agregar(p);

            } else if (opcion == 2) {

                gestion.mostrar();

            } else if (opcion == 3) {

                System.out.print("Id a buscar: ");
                int id = sc.nextInt();

                Producto p = gestion.buscar(id);

                if (p != null) {
                    System.out.println(p.nombre + " $" + p.precio + " Stock:" + p.stock);
                } else {
                    System.out.println("No encontrado");
                }

            } else if (opcion == 4) {

                System.out.print("Id a eliminar: ");
                int id = sc.nextInt();
                gestion.eliminar(id);
            }
        }
    }
}