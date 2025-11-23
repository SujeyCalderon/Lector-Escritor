public class Lector implements Runnable {
    private final Recurso recurso;
    private final Monitor monitor;
    private final int id;
    private final int iteraciones;

    public Lector(int id, Recurso recurso, Monitor monitor, int iteraciones) {
        this.id = id;
        this.recurso = recurso;
        this.monitor = monitor;
        this.iteraciones = iteraciones;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < iteraciones; i++) {
                // solicitar permiso para leer
                monitor.startRead();
                try {
                    // sección crítica de lectura
                    String valor = recurso.leer(id);
                    System.out.printf("Lector %d leyendo: %s (iter %d)%n", id, valor, i + 1);
                    // simular tiempo de lectura
                    Thread.sleep(200 + (int)(Math.random() * 300));
                } finally {
                    monitor.endRead();
                }
                // pequeña espera fuera de la sección crítica
                Thread.sleep(100 + (int)(Math.random() * 200));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Lector " + id + " interrumpido.");
        }
    }
}
