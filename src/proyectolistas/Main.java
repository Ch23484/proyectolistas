package proyectolistas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Tipos de listas enlazadas ===");
        System.out.println("1. Simplemente enlazada");
        System.out.println("2. Doblemente enlazada");
        System.out.println("3. Circular");
        System.out.print("Selecciona el tipo de lista: ");
        int tipo = sc.nextInt();

        boolean doubly = (tipo == 2);
        boolean circular = (tipo == 3);
        LinkedList<String> lista = new LinkedList<>(doubly, circular);

        int opcion;
        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar elemento");
            System.out.println("3. Buscar elemento");
            System.out.println("4. Mostrar lista");
            System.out.println("5. Ejemplos de tipos de datos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingresa el valor a insertar: ");
                    lista.insert(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("Ingresa el valor a eliminar: ");
                    lista.delete(sc.nextLine());
                }
                case 3 -> {
                    System.out.print("Ingresa el valor a buscar: ");
                    System.out.println(lista.search(sc.nextLine()) ? "Encontrado" : "No encontrado");
                }
                case 4 -> lista.display();
                case 5 -> {
                    System.out.println("\n--- Ejemplo con genéricos ---");
                    DataTypeExamples.ejemploStrings();
                    DataTypeExamples.ejemploNumeros();
                    DataTypeExamples.ejemploContactos();
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}
