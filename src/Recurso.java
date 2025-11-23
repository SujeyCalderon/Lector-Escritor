public class Recurso {
    private String data = "Valor inicial";
    private final Monitor monitor;

    public Recurso(Monitor monitor) {
        this.monitor = monitor;
    }

    public String leer(int lectorId) {
        return data;
    }

    public void escribir(String nuevoValor, int escritorId) {
        this.data = nuevoValor;
    }
}
