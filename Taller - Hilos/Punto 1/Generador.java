import java.util.Random;

/**
 * CLASE: Generador
 * 
 * Esta clase representa un hilo que genera paquetes de red continuamente
 * a intervalos de tiempo regulares. Los paquetes se anadena a una cola
 * compartida que sera procesada por otros hilos.
 * 
 * Caracteristicas:
 * - Hereda de Thread para funcionar en paralelo
 * - Velocidad configurable (pode ser rapido, normal o lento)
 * - Cantidad de paquetes configurable
 * - Maneja excepciones de interrupcion
 * 
 * @author Estudiante de Sistemas Telematicos
 * @version 1.0
 */
public class Generador extends Thread {

    // Referencia compartida a la cola
    private ColaPaquetes cola;
    
    // Contador que incrementa con cada paquete generado
    private int contador = 1;
    
    // Velocidad de generacion: tiempo en ms entre paquetes
    // Valor pequeno = generador rapido / Valor grande = generador lento
    private int velocidad;
    
    // Numero maximo de paquetes que generara
    private int maxPaquetes;

    /**
     * Constructor de Generador.
     * 
     * @param cola Referencia a la cola compartida donde anadir paquetes
     * @param velocidad Milisegundos de espera entre paquetes (ms)
     * @param maxPaquetes Numero total de paquetes a generar
     */
    public Generador(ColaPaquetes cola, int velocidad, int maxPaquetes) {
        this.cola = cola;
        this.velocidad = velocidad;
        this.maxPaquetes = maxPaquetes;
        setName("Generador (velocidad:" + velocidad + "ms)");
    }

    /**
     * METODO: run
     * 
     * Metodo principal ejecutado en el hilo.
     * Genera paquetes secuencialmente hasta alcanzar el maximo.
     * 
     * Flujo:
     * 1. Muestra mensaje de inicio
     * 2. Genera paquetes 1, 2, 3, ..., maxPaquetes
     * 3. Para cada paquete:
     *    - Lo anade a la cola (puede esperar si esta llena)
     *    - Espera "velocidad" milisegundos
     * 4. Muestra mensaje de termino
     */
    @Override
    public void run() {
        System.out.println("[>] Generador iniciado - Velocidad: " + velocidad + "ms");
        
        // BUCLE PRINCIPAL: Generar todos los paquetes
        while (contador <= maxPaquetes) {
            try {
                // Anadir paquete a la cola (puede bloquearse si esta llena)
                cola.agregarPaquete(contador++);
                
                // Esperar antes de generar el proximo paquete
                // Simula el tiempo que tarda en crear un nuevo paquete
                Thread.sleep(velocidad);
                
            } catch (InterruptedException e) {
                System.err.println("[X] Generador interrumpido: " + e.getMessage());
                break;
            }
        }
        
        System.out.println("[>] Generador terminado (" + (contador - 1) + " paquetes)");
    }
}

/*
 * ============================================================================
 * EXPLICACION SIMPLE DE COMO FUNCIONA EL GENERADOR:
 * ============================================================================
 * 
 * 1. QUE HACE:
 *    - Es un hilo que funciona independientemente
 *    - Crea paquetes uno a uno
 *    - Los mete en una cola compartida
 *    - Luego espera un tiempo configurado
 * 
 * 2. VELOCIDAD (parametro importante):
 *    - velocidad = 50ms  --> Generador MUY RAPIDO (genera 20 paquetes/seg)
 *    - velocidad = 300ms --> Generador NORMAL (genera 3 paquetes/seg)
 *    - velocidad = 800ms --> Generador LENTO (genera 1 paquete/seg)
 *
 * 3. SINCRONIZACION:
 *    - Cuando llama a cola.agregarPaquete(), puede esperar
 *    - Si la cola esta llena (10 paquetes), se duerme hasta que haya espacio
 *    - Los procesadores lo despiertan cuando retiran paquetes
 * 
 * 4. FLUJO DE EJECUCION:
 *    while (contador <= maxPaquetes) {
 *        1. agregarPaquete(contador++) -> Anade paq y incrementa contador
 *        2. Thread.sleep(velocidad)   -> Espera X milisegundos
 *        3. Repite...
 *    }
 * 
 * EJEMPLO CON velocidad=100ms y maxPaquetes=5:
 *    Tiempo 0ms:    Genera paquete 1
 *    Tiempo 100ms:  Genera paquete 2
 *    Tiempo 200ms:  Genera paquete 3
 *    Tiempo 300ms:  Genera paquete 4
 *    Tiempo 400ms:  Genera paquete 5
 *    Tiempo 500ms:  TERMINA
 * ============================================================================
 */
