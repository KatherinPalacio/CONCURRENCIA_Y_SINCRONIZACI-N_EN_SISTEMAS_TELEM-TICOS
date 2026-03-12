import java.util.LinkedList;
import java.util.Queue;

/**
 * CLASE: ColaPaquetes
 * 
 * Esta clase implementa una cola sincronizada para manejar paquetes en una 
 * red. Es thread-safe y controla el flujo de paquetes entre el generador 
 * y los procesadores.
 * 
 * Responsabilidades:
 * - Almacenar paquetes en una cola con capacidad maxima
 * - Sincronizar acceso entre multiples hilos
 * - Bloquear al generador cuando la cola esta llena
 * - Bloquear a los procesadores cuando la cola esta vacia
 * - Registrar estadisticas de operaciones
 * 
 * @author Estudiante de Sistemas Telematicos
 * @version 1.0
 */
public class ColaPaquetes {

    // Estructura de datos: Cola FIFO (First In First Out)
    private Queue<Integer> cola = new LinkedList<>();
    
    // Capacidad maxima de paquetes que puede contener la cola
    private int capacidad;
    
    // Estadisticas para analizar el comportamiento
    private int paquetesGenerados = 0;
    private int paquetesTransmitidos = 0;
    private long bloqueosTotalesGenerador = 0;
    private long bloqueosTotalesProcesador = 0;

    /**
     * Constructor de ColaPaquetes.
     * Inicializa la cola vacia con una capacidad maxima especifica.
     * 
     * @param capacidad Numero maximo de paquetes que puede almacenar
     */
    public ColaPaquetes(int capacidad) {
        this.capacidad = capacidad;
    }

    /**
     * METODO: agregarPaquete
     * 
     * Anade un paquete a la cola de forma segura.
     * - Si la cola esta llena, el generador espera con wait()
     * - Cuando hay espacio, anade el paquete
     * - Notifica a otros hilos que hay datos disponibles
     * 
     * @param paquete Numero/identificador del paquete a anadir
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     */
    public synchronized void agregarPaquete(int paquete) throws InterruptedException {

        long tiempoInicio = System.currentTimeMillis();
        int intentosBloqueados = 0;

        // SINCRONIZACION: Esperar si la cola esta llena
        while (cola.size() == capacidad) {
            intentosBloqueados++;
            System.out.println("[BLOQUEO GENERADOR] Cola llena (" + cola.size() + "/" + capacidad + 
                             "). Generador espera...");
            wait(); // El generador se duerme hasta que haya espacio
        }

        // Registrar tiempo de bloqueo si ocurrio
        if (intentosBloqueados > 0) {
            long tiempoBloqueo = System.currentTimeMillis() - tiempoInicio;
            bloqueosTotalesGenerador += tiempoBloqueo;
        }

        // Anadir paquete y actualizar estadisticas
        cola.add(paquete);
        paquetesGenerados++;

        System.out.println("[GENERADO] Paquete #" + paquete + 
                         " -> Cola: " + cola.size() + "/" + capacidad);

        // SINCRONIZACION: Despertar a otros hilos que esperaban
        notifyAll();
    }

    /**
     * METODO: retirarPaquete
     * 
     * Retira un paquete de la cola de forma segura.
     * - Si la cola esta vacia, el procesador espera con wait()
     * - Cuando hay paquetes, retira el primero (FIFO)
     * - Notifica a otros hilos que hay espacio disponible
     * 
     * @return El numero/identificador del paquete retirado
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     */
    public synchronized int retirarPaquete() throws InterruptedException {

        long tiempoInicio = System.currentTimeMillis();
        int intentosBloqueados = 0;

        // SINCRONIZACION: Esperar si la cola esta vacia
        while (cola.isEmpty()) {
            intentosBloqueados++;
            System.out.println("[BLOQUEO PROCESADOR] Cola vacia. Procesador espera...");
            wait(); // El procesador se duerme hasta que haya paquetes
        }

        // Registrar tiempo de bloqueo si ocurrio
        if (intentosBloqueados > 0) {
            long tiempoBloqueo = System.currentTimeMillis() - tiempoInicio;
            bloqueosTotalesProcesador += tiempoBloqueo;
        }

        // Retirar paquete (el primero que entro) y actualizar estadisticas
        int paquete = cola.poll(); // Retira y devuelve el primer elemento
        paquetesTransmitidos++;

        System.out.println("[TRANSMITIDO] Paquete #" + paquete + 
                         " -> Cola restante: " + cola.size() + "/" + capacidad);

        // SINCRONIZACION: Despertar a otros hilos que esperaban
        notifyAll();

        return paquete;
    }

    /**
     * METODO: mostrarEstadisticas
     * 
     * Imprime un reporte detallado del comportamiento de la simulacion.
     * Util para analizar si el generador o procesadores se quedan bloqueados.
     */
    public synchronized void mostrarEstadisticas() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ESTADISTICAS DE LA SIMULACION");
        System.out.println("=".repeat(70));
        System.out.println("Paquetes generados:      " + paquetesGenerados);
        System.out.println("Paquetes transmitidos:   " + paquetesTransmitidos);
        System.out.println("En cola:                 " + cola.size());
        System.out.println("Tiempo bloqueado (Generador): " + bloqueosTotalesGenerador + " ms");
        System.out.println("Tiempo bloqueado (Procesador): " + bloqueosTotalesProcesador + " ms");
        System.out.println("=".repeat(70) + "\n");
    }

    /**
     * METODO: getTamanioCola
     * 
     * Retorna el numero actual de paquetes en la cola.
     * 
     * @return Cantidad de paquetes almacenados actualmente
     */
    public synchronized int getTamanioCola() {
        return cola.size();
    }
}

/*
 * ============================================================================
 * EXPLICACION SIMPLE DE COMO FUNCIONA ColaPaquetes:
 * ============================================================================
 * 
 * 1. LA COLA:
 *    - Es como un tunel donde entran paquetes por un lado y salen por otro
 *    - Maxima 10 paquetes (no caben mas)
 *    - Orden FIFO: el primero que entra es el primero que sale
 * 
 * 2. SINCRONIZACION (Lo mas importante):
 *    - Usa "synchronized" para que solo 1 hilo acceda a la vez
 *    - Usa "wait()" para hacer dormir un hilo si no puede continuar:
 *      * Generador: espera si la cola esta llena
 *      * Procesador: espera si la cola esta vacia
 *    - Usa "notifyAll()" para despertar a los otros hilos
 *
 * 3. ESTADISTICAS:
 *    - Cuenta cuantos paquetes entraron y salieron
 *    - Mide cuanto tiempo estuvo bloqueado cada uno
 *    - Sirve para saber si el sistema esta desbalanceado
 * 
 * EJEMPLO:
 *    - Si el generador rapido bloquea mucho = generador es muy rapido
 *    - Si el procesador bloquea mucho = generador es muy lento
 * ============================================================================
 */
