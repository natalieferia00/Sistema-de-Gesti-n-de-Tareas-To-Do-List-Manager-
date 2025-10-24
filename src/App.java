import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese la descripción de la nueva tarea: ");
                        String desc = scanner.nextLine();
                        gestor.agregarTarea(desc);
                        break;
                    case 2:
                        mostrarTareas(gestor);
                        break;
                    case 3:
                        System.out.print("Ingrese el ID de la tarea a completar: ");
                        int idCompletar = scanner.nextInt();
                        if (!gestor.marcarCompletada(idCompletar)) {
                            System.out.println("Error: Tarea con ID " + idCompletar + " no encontrada.");
                        }
                        break;
                    case 4:
                        System.out.print("Ingrese el ID de la tarea a eliminar: ");
                        int idEliminar = scanner.nextInt();
                        if (gestor.eliminarTarea(idEliminar)) {
                            System.out.println("Tarea #" + idEliminar + " eliminada.");
                        } else {
                            System.out.println("Error: Tarea con ID " + idEliminar + " no encontrada.");
                        }
                        break;
                    case 0:
                        gestor.guardarTareas();
                        System.out.println("Saliendo del gestor de tareas. ¡Adiós!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("Entrada inválida. Ingrese un número para la opción.");
                scanner.nextLine(); // Limpiar el buffer
                opcion = -1;
            }

        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Gestor de Tareas ---");
        System.out.println("1. Agregar nueva tarea");
        System.out.println("2. Ver todas las tareas");
        System.out.println("3. Marcar tarea como completada");
        System.out.println("4. Eliminar tarea");
        System.out.println("0. Guardar y Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void mostrarTareas(GestorTareas gestor) {
        if (gestor.obtenerTodasLasTareas().isEmpty()) {
            System.out.println("\n--- Lista de Tareas Vacía ---");
            return;
        }
        System.out.println("\n--- Lista de Tareas ---");
        gestor.obtenerTodasLasTareas().forEach(System.out::println);
    }
}