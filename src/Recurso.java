public class Recurso {
    private String data = "Valor inicial";
    private final Monitor monitor;

    public Recurso(Monitor monitor) {
        this.monitor = monitor;
    }

    // Método para que los lectores lean el recurso
    public String leer(int lectorId) {
        return data;
    }

    // Método para que los escritores modifiquen el recurso
    public void escribir(String nuevoValor, int escritorId) {
        this.data = nuevoValor;
    }
}
