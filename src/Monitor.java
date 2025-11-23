public class Monitor {
    private int readers = 0;        // lectores activos
    private int writers = 0;        // escritores activos (0 o 1)
    private int waitingWriters = 0; // escritores esperando

    // Lector solicita entrar a leer
    public synchronized void startRead() throws InterruptedException {
        while (writers > 0) {
            wait();
        }
        readers++;
    }

    // Lector termina de leer
    public synchronized void endRead() {
        readers--;
        // notificar a todos: escritores pueden entrar si no quedan lectores
        notifyAll();
    }

    // Escritor solicita entrar a escribir
    public synchronized void startWrite() throws InterruptedException {
        waitingWriters++;
        try {
            // Espera si hay lectores o escritores activos
            while (readers > 0 || writers > 0) {
                wait();
            }
        } finally {
            waitingWriters--;
        }
        writers++;
    }

    // Escritor termina de escribir
    public synchronized void endWrite() {
        writers--;
        // notificar a todos (lectores y escritores)
        notifyAll();
    }
}
