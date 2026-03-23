import java.util.Scanner; // Importamos Scanner para leer datos por consola

// Clase principal donde se ejecuta el programa
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Objeto para leer entradas
        ArbolBinario arbol = new ArbolBinario(); // Creamos el árbol

        int opcion; // Variable para guardar la opción del menú
        int valor;  // Variable para guardar números ingresados

        // Ciclo que se repite hasta que el usuario elija salir
        do {

            // Mostramos el menú
            System.out.println("\n--- MENU ARBOL BINARIO ---");
            System.out.println("1. Insertar numero");
            System.out.println("2. Mostrar Inorden");
            System.out.println("3. Buscar numero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt(); // Leemos la opción del usuario

            // Evaluamos la opción elegida
            switch (opcion) {

                case 1:
                    // Insertar número en el árbol
                    System.out.print("Ingrese numero: ");
                    valor = sc.nextInt();

                    // Llamamos al método insertar y actualizamos la raíz del árbol
                    arbol.raiz = arbol.insertar(arbol.raiz, valor);

                    System.out.println("Numero insertado correctamente.");
                    break;

                case 2:
                    // Mostrar recorrido inorden
                    System.out.println("Recorrido Inorden:");
                    arbol.inorden(arbol.raiz); // Llamamos al método
                    System.out.println(); // Salto de línea
                    break;

                case 3:
                    // Buscar número en el árbol
                    System.out.print("Ingrese numero a buscar: ");
                    valor = sc.nextInt();

                    // Llamamos al método buscar
                    if (arbol.buscar(arbol.raiz, valor)) {
                        System.out.println("El numero SI existe en el arbol.");
                    } else {
                        System.out.println("El numero NO existe en el arbol.");
                    }
                    break;

                case 4:
                    // Opción para salir
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    // En caso de opción inválida
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4); // El ciclo termina cuando elige 4

        sc.close(); // Cerramos Scanner
    }
}