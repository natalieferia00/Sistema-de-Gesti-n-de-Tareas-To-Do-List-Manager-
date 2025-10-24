import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorTareas {
    private List<Tarea> listaTareas;
    private final String NOMBRE_ARCHIVO = "tareas.csv";
    private int nextId;

    public GestorTareas() {
        listaTareas = new ArrayList<>();
        nextId = 1;
        cargarTareas(); // Intenta cargar al iniciar
    }

    // --- Métodos de Persistencia (I/O) ---

    public void cargarTareas() {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("No se encontró el archivo de tareas. Iniciando vacío.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int maxId = 0;
            while ((linea = br.readLine()) != null) {
                Tarea tarea = Tarea.fromCSV(linea); // Deserialización
                listaTareas.add(tarea);
                if (tarea.getId() > maxId) {
                    maxId = tarea.getId();
                }
            }
            nextId = maxId + 1; // Asegura que el ID de la nueva tarea sea único
            System.out.println("Tareas cargadas exitosamente.");
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error al cargar las tareas: " + e.getMessage());
            // Si hay un error al cargar, es mejor empezar vacío para evitar un bucle de errores
            listaTareas.clear();
            nextId = 1;
        }
    }

    public void guardarTareas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(NOMBRE_ARCHIVO))) {
            for (Tarea tarea : listaTareas) {
                pw.println(tarea.toCSV()); // Serialización
            }
            System.out.println("Tareas guardadas exitosamente en " + NOMBRE_ARCHIVO);
        } catch (IOException e) {
            System.err.println("Error al guardar las tareas: " + e.getMessage());
        }
    }

    // --- Métodos de Lógica de Negocio (CRUD) ---

    public void agregarTarea(String descripcion) {
        Tarea nuevaTarea = new Tarea(nextId++, descripcion);
        listaTareas.add(nuevaTarea);
        System.out.println("Tarea #" + nuevaTarea.getId() + " agregada.");
    }

    public List<Tarea> obtenerTodasLasTareas() {
        return listaTareas;
    }

    public boolean marcarCompletada(int id) {
        for (Tarea tarea : listaTareas) {
            if (tarea.getId() == id) {
                if (!tarea.isCompletada()) {
                    tarea.marcarComoCompletada();
                    System.out.println("Tarea #" + id + " marcada como COMPLETA.");
                    return true;
                } else {
                    System.out.println("Tarea #" + id + " ya estaba completa.");
                    return true;
                }
            }
        }
        return false; // Tarea no encontrada
    }

    public boolean eliminarTarea(int id) {
        return listaTareas.removeIf(t -> t.getId() == id);
    }
}