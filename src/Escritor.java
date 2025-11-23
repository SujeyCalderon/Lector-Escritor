public class Escritor implements Runnable {
    private final Recurso recurso;
    private final Monitor monitor;
    private final int id;
    private final int iteraciones;

    public Escritor(int id, Recurso recurso, Monitor monitor, int iteraciones) {
        this.id = id;
        this.recurso = recurso;
        this.monitor = monitor;
        this.iteraciones = iteraciones;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < iteraciones; i++) {
                // solicitar permiso para escribir
                monitor.startWrite();
                try {
                    // sección crítica de escritura
                    String nuevoValor = "Escrito por E" + id + " #" + (i + 1);
                    System.out.printf("Escritor %d escribiendo: %s%n", id, nuevoValor);
                    recurso.escribir(nuevoValor, id);
                    // simular tiempo de escritura
                    Thread.sleep(300 + (int)(Math.random() * 400));
                } finally {
                    monitor.endWrite();
                }
                // esperar fuera de la sección crítica
                Thread.sleep(300 + (int)(Math.random() * 400));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Escritor " + id + " interrumpido.");
        }
    }
}
