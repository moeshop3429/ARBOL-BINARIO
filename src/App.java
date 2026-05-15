import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n--- Menú Árbol Binario de Búsqueda ---");
            System.out.println("1. Insertar valor");
            System.out.println("2. Eliminar valor");
            System.out.println("3. Buscar valor");
            System.out.println("4. Mostrar recorridos");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa el valor a insertar: ");
                        int valInsertar = scanner.nextInt();
                        arbol.insert(valInsertar);
                        System.out.println("Valor " + valInsertar + " insertado.");
                        break;
                    case 2:
                        System.out.print("Ingresa el valor a eliminar: ");
                        int valEliminar = scanner.nextInt();
                        arbol.delete(valEliminar);
                        System.out.println("Valor " + valEliminar + " eliminado (si existía).");
                        break;
                    case 3:
                        System.out.print("Ingresa el valor a buscar: ");
                        int valBuscar = scanner.nextInt();
                        boolean encontrado = arbol.search(valBuscar);
                        if (encontrado) {
                            System.out.println("¡El valor " + valBuscar + " sí está en el árbol!");
                        } else {
                            System.out.println("El valor " + valBuscar + " no se encontró.");
                        }
                        break;
                    case 4:
                        System.out.println("Recorridos del árbol:");
                        System.out.print("In-Order   : ");
                        arbol.recorridoInOrder();
                        System.out.print("Pre-Order  : ");
                        arbol.recorridoPreOrder();
                        System.out.print("Post-Order : ");
                        arbol.recorridoPostOrder();
                        break;
                    case 5:
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intenta de nuevo.");
                }
            } else {
                System.out.println("Por favor ingresa un número válido.");
                scanner.next(); // Limpiar entrada inválida
            }
        }
        scanner.close();
    }
}
