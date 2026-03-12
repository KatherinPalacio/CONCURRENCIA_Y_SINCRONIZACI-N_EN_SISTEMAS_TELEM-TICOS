/**
 * CLASE: Procesador
 * 
 * Esta clase representa un hilo que procesa (transmite) paquetes desde
 * una cola compartida. Simula la transmision de datos en una red.
 * 
 * Caracteristicas:
 * - Hereda de Thread para funcionar en paralelo
 * - Puede haber multiples procesadores trabajando simultaneamente
 * - Tiempo de transmision configurable
 * - Se bloquea si no hay paquetes disponibles
 * 
 * @author Estudiante de Sistemas Telematicos
 * @version 1.0
 */
public class Procesador extends Thread {

    // Referencia compartida a la cola
    private ColaPaquetes cola;
    
    // Nombre identificador del procesador (ej: "Procesador 1")
    private String nombre;
    
    // Tiempo en ms que tarda en transmitir un paquete
    private int tiempoTransmision;

    /**
     * Constructor de Procesador.
     * 
     * @param cola Referencia a la cola compartida de donde extraer paquetes
     * @param nombre Identificador del procesador (descriptivo)
     * @param tiempoTransmision Milisegundos que tarda en transmitir cada paquete
     */
    public Procesador(ColaPaquetes cola, String nombre, int tiempoTransmision) {
        this.cola = cola;
        this.nombre = nombre;
        this.tiempoTransmision = tiempoTransmision;
        setName(nombre);
    }

    /**
     * METODO: run
     * 
     * Metodo principal ejecutado en el hilo.
     * Procesa paquetes indefinidamente (hasta ser interrumpido).
     * 
     * Flujo de cada paquete:
     * 1. Retira paquete de la cola (espera si esta vacia)
     * 2. Simula la transmision (sleep)
     * 3. Muestra que completo la transmision
     * 4. Repite infinitamente
     */
    @Override
    public void run() {
        System.out.println("[<] " + nombre + " iniciado - Tiempo transmision: " + tiempoTransmision + "ms");
        
        try {
            // BUCLE INFINITO: Procesar paquetes continuamente
            while (true) {
                // Retira un paquete de la cola
                // Si la cola esta vacia, espera hasta que haya paquetes
                int paquete = cola.retirarPaquete();

                // Muestra que comenzo a transmitir
                System.out.println("[v] " + nombre + " transmitiendo paquete #" + paquete);

                // Simula el tiempo de transmision en la red
                // En un sistema real esto seria el tiempo de enviar datos
                Thread.sleep(tiempoTransmision);

                // Muestra que termino la transmision
                System.out.println("[OK] " + nombre + " completo transmision del paquete #" + paquete);

                // El bucle continua, listo para el proximo paquete
            }
            
        } catch (InterruptedException e) {
            System.err.println("[X] " + nombre + " interrumpido: " + e.getMessage());
        }
    }
}

/*
 * ============================================================================
 * EXPLICACION SIMPLE DE COMO FUNCIONA EL PROCESADOR:
 * ============================================================================
 * 
 * 1. QUE HACE:
 *    - Es un hilo que funciona independientemente
 *    - Toma paquetes de la cola uno a uno
 *    - Simula el tiempo que tarda en enviar/procesar cada paquete
 *    - Repite infinitamente
 * 
 * 2. TIEMPO DE TRANSMISION (parametro importante):
 *    - tiempoTransmision = 300ms --> Transmite 3 paquetes/segundo
 *    - tiempoTransmision = 400ms --> Transmite 2.5 paquetes/segundo
 *    - tiempoTransmision = 800ms --> Transmite 1 paquete/segundo
 *
 * 3. SINCRONIZACION:
 *    - Cuando llama a cola.retirarPaquete(), puede esperar
 *    - Si la cola esta vacia, se duerme hasta que haya paquetes
 *    - El generador lo despierta cuando anade nuevos paquetes
 * 
 * 4. FLUJO DE EJECUCION:
 *    while (true) {  // Infinito
 *        1. retirarPaquete()           -> Obtiene un paquete (puede esperar)
 *        2. Thread.sleep(tiempoTrans)  -> Simula la transmision
 *        3. Repite...
 *    }
 * 
 * 5. MULTIPLES PROCESADORES:
 *    - Pueden haber varios procesadores simultaneamente
 *    - Cada uno retira paquetes de la misma cola
 *    - El "monitor" (synchronized) asegura que no se retiren duplicados
 *    - Esto acelera el procesamiento total
 * 
 * EJEMPLO CON tiempoTransmision=200ms:
 *    Tiempo 0ms:    Retira paquete 1, comienza transmision
 *    Tiempo 200ms:  Termina paquete 1, retira paquete 2
 *    Tiempo 400ms:  Termina paquete 2, retira paquete 3
 *    etc...
 * ============================================================================
 */
