public class Tarea {
    private int id;
    private String descripcion;
    private boolean completada;

    // Constructor
    public Tarea(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.completada = false;
    }

    // Constructor estático para cargar desde CSV (Serialización manual)
    public static Tarea fromCSV(String csvLine) {
        String[] partes = csvLine.split("\\|"); // Usamos | como delimitador
        if (partes.length != 3) {
            throw new IllegalArgumentException("Formato CSV de tarea inválido.");
        }
        int id = Integer.parseInt(partes[0]);
        String desc = partes[1];
        boolean comp = Boolean.parseBoolean(partes[2]);

        Tarea tarea = new Tarea(id, desc);
        tarea.setCompletada(comp);
        return tarea;
    }

    // Método para guardar a CSV
    public String toCSV() {
        return id + "|" + descripcion + "|" + completada;
    }

    // Métodos de Comportamiento
    public void marcarComoCompletada() {
        this.completada = true;
    }

    // Getters y Setters (Necesarios para el estado)
    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    @Override
    public String toString() {
        String estado = completada ? "[COMPLETADA]" : "[PENDIENTE]";
        return id + ". " + estado + " " + descripcion;
    }
}