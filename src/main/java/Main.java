//juan camilo meneses galeano 3144615

import db.ConexionBD;
import model.Bicicleta;
import repository.BicicletaRepository;
import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Connection conexion = ConexionBD.obtenerConexion();
        if (conexion == null)
            return;

        BicicletaRepository repo = new BicicletaRepository(conexion);
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n INVENTARIO DE BICICLETAS ");
            System.out.println("1. Agregar bicicleta");
            System.out.println("2. Lista de bicicletas");
            System.out.println("3. Buscar bicicleta por ID");
            System.out.println("4. Eliminar bicicleta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();
                    System.out.print("Color: ");
                    String color = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Estado (nueva/usada): ");
                    String estado = sc.nextLine();

                    Bicicleta nueva = new Bicicleta(marca, modelo, tipo, color, precio, cantidad, estado);
                    repo.insertarBicicleta(nueva);
                }
                case 2 -> {
                    List<Bicicleta> lista = repo.listarBicicletas();
                    System.out.println("\nInventario de bicicletas:");
                    lista.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Ingrese el ID: ");
                    int id = sc.nextInt();
                    Bicicleta bici = repo.buscarPorId(id);
                    System.out.println(bici != null ? bici : "No encontrada");
                }
                case 4 -> {
                    System.out.print("Ingrese el ID a eliminar: ");
                    int id = sc.nextInt();
                    repo.eliminarBicicleta(id);
                }
                case 0 -> System.out.println(" Saliendo.");
                default -> System.out.println(" Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
