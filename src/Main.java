public class Main {
    public static void main(String[] args) {
        Monitor monitor = new Monitor();
        Recurso recurso = new Recurso(monitor);

        int numLectores = 3;
        int numEscritores = 2;
        int iteraciones = 5; // cuántas veces cada hilo lee/escribe

        // Crear y arrancar lectores
        for (int i = 1; i <= numLectores; i++) {
            Thread t = new Thread(new Lector(i, recurso, monitor, iteraciones), "Lector-" + i);
            t.start();
        }

        // Crear y arrancar escritores
        for (int i = 1; i <= numEscritores; i++) {
            Thread t = new Thread(new Escritor(i, recurso, monitor, iteraciones), "Escritor-" + i);
            t.start();
        }
    }
}
