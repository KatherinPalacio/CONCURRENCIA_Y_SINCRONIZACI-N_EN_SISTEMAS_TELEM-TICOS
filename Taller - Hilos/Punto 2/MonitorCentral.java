import java.util.HashMap;
import java.util.Map;

/**
 * Recurso compartido entre todos los hilos Router.
 * Debe estar sincronizado para evitar condiciones de carrera.
 */
public class MonitorCentral {

    private final Map<String, Integer> ultimaMetricaPorRouter = new HashMap<>();
    private long totalMuestras = 0;

    /**
     * Metodo sincronizado para recibir metricas de CPU desde los routers.
     */
    public synchronized void recibirMetrica(String routerId, int usoCpu) {
        ultimaMetricaPorRouter.put(routerId, usoCpu);
        totalMuestras++;

        System.out.println("[MONITOR] Dato recibido de " + routerId + ": " + usoCpu + "% CPU");

        if (usoCpu > 80) {
            System.out.println("[ALERTA] " + routerId + " supera 80% de uso de CPU (" + usoCpu + "%)");
        }
    }

    /**
     * Metodo sincronizado para calcular el promedio general usando la ultima
     * metrica reportada por cada router.
     */
    public synchronized double calcularPromedioGeneral() {
        if (ultimaMetricaPorRouter.isEmpty()) {
            return 0.0;
        }

        int suma = 0;
        for (int valor : ultimaMetricaPorRouter.values()) {
            suma += valor;
        }

        return (double) suma / ultimaMetricaPorRouter.size();
    }

    /**
     * Metodo sincronizado para imprimir un resumen cada 5 segundos.
     */
    public synchronized void mostrarResumen() {
        System.out.println("\n==================================================");
        System.out.println("[RESUMEN CENTRAL] Ultimas metricas por router");

        for (Map.Entry<String, Integer> entry : ultimaMetricaPorRouter.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue() + "% CPU");
        }

        double promedio = calcularPromedioGeneral();
        System.out.printf("Promedio general actual: %.2f%% CPU%n", promedio);
        System.out.println("Muestras totales recibidas: " + totalMuestras);
        System.out.println("==================================================\n");
    }
}

/*
 * EXPLICACION RAPIDA:
 * 1) Esta clase es el "buffer compartido" del sistema de monitoreo.
 * 2) Varios routers escriben al mismo tiempo, por eso usar synchronized es clave.
 * 3) Si no se sincroniza:
 *    - dos hilos pueden pisarse al escribir en el HashMap,
 *    - se pueden perder datos,
 *    - el promedio puede salir incorrecto,
 *    - incluso puede aparecer comportamiento inconsistente en ejecucion.
 */
