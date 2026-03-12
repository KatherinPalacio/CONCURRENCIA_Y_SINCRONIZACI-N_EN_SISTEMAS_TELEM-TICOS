import java.util.Random;

/**
 * Hilo que simula un router real enviando metricas cada 2 segundos.
 */
public class RouterMonitor extends Thread {

    private final String routerId;
    private final MonitorCentral monitorCentral;
    private final Random random = new Random();

    public RouterMonitor(String routerId, MonitorCentral monitorCentral) {
        this.routerId = routerId;
        this.monitorCentral = monitorCentral;
    }

    @Override
    public void run() {
        System.out.println("[" + routerId + "] Iniciado. Enviando metricas cada 2 segundos.");

        try {
            while (!Thread.currentThread().isInterrupted()) {
                int usoCpu = random.nextInt(101); // 0 a 100
                monitorCentral.recibirMetrica(routerId, usoCpu);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("[" + routerId + "] Detenido.");
    }
}

/*
 * EXPLICACION RAPIDA:
 * 1) Cada objeto RouterMonitor es un router independiente (hilo separado).
 * 2) Cada 2 segundos genera un uso CPU aleatorio y lo envia al monitor central.
 * 3) El bucle termina cuando el hilo es interrumpido desde la clase principal.
 */
