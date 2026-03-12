/**
 * Punto de entrada del Punto 2.
 * Simula 3 routers y un sistema central de monitoreo.
 */
public class SimulacionMonitoreoRed {

    public static void main(String[] args) {
        MonitorCentral monitorCentral = new MonitorCentral();

        RouterMonitor router1 = new RouterMonitor("Router-Sede-Norte", monitorCentral);
        RouterMonitor router2 = new RouterMonitor("Router-Sede-Centro", monitorCentral);
        RouterMonitor router3 = new RouterMonitor("Router-Sede-Sur", monitorCentral);

        Thread reporteCentral = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    Thread.sleep(5000);
                    monitorCentral.mostrarResumen();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "ReporteCentral");

        router1.start();
        router2.start();
        router3.start();
        reporteCentral.start();

        try {
            // Duracion de la simulacion para clase/laboratorio.
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        router1.interrupt();
        router2.interrupt();
        router3.interrupt();
        reporteCentral.interrupt();

        try {
            router1.join();
            router2.join();
            router3.join();
            reporteCentral.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Simulacion finalizada.");
    }
}

/*
 * EXPLICACION RAPIDA:
 * 1) Crea un monitor central compartido.
 * 2) Crea 3 routers (3 hilos productores de metricas).
 * 3) Crea un hilo adicional que cada 5 segundos calcula el promedio general.
 * 4) Corre todo por 30 segundos y luego detiene ordenadamente los hilos.
 *
 * Relacion con Productor-Consumidor:
 * - Productores: RouterMonitor (producen metricas)
 * - Recurso compartido: MonitorCentral
 * - Consumidor/analizador: hilo reporteCentral (lee y resume datos)
 */
