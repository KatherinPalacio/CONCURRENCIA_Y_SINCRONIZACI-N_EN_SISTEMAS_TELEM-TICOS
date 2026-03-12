/**
 * CLASE: SimulacionRed
 * 
 * Clase principal que orquesta la simulacion completa de una cola de 
 * transmision de paquetes en una red.
 * 
 * Ejecuta 3 pruebas con diferentes velocidades del generador para analizar:
 * - El impacto de la velocidad en los bloqueos
 * - El comportamiento cuando hay desbalance entre generador y procesadores
 * - La eficiencia general del sistema
 * 
 * @author Estudiante de Sistemas Telematicos
 * @version 1.0
 */
public class SimulacionRed {

    /**
     * METODO MAIN
     * 
     * Punto de entrada del programa.
     * Ejecuta 3 simulaciones con diferentes parametros para demostrar
     * el comportamiento basico, rapido y lento del generador.
     */
    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("====================================================================");
        System.out.println("  SIMULACION DE COLA DE TRANSMISION DE PAQUETES EN RED");
        System.out.println("  - Cola maxima: 10 paquetes");
        System.out.println("  - 1 Generador + 2 Procesadores");
        System.out.println("====================================================================\n");

        // PRUEBA 1: VELOCIDAD RAPIDA (Muchos bloqueos esperado)
        System.out.println(">>> PRUEBA 1: GENERADOR RAPIDO (50ms) <<<\n");
        ejecutarSimulacion(50, 30);
        
        System.out.println("\n" + "=".repeat(70) + "\n");
        
        // PRUEBA 2: VELOCIDAD NORMAL (Balance)
        System.out.println(">>> PRUEBA 2: GENERADOR NORMAL (300ms) <<<\n");
        ejecutarSimulacion(300, 30);
        
        System.out.println("\n" + "=".repeat(70) + "\n");
        
        // PRUEBA 3: VELOCIDAD LENTA (Poco uso de la cola)
        System.out.println(">>> PRUEBA 3: GENERADOR LENTO (800ms) <<<\n");
        ejecutarSimulacion(800, 20);
        
        System.out.println("\n[OK] SIMULACION COMPLETADA");
    }

    /**
     * METODO: ejecutarSimulacion
     * 
     * Ejecuta una simulacion con parametros personalizados.
     * 
     * Pasos:
     * 1. Crea una cola con capacidad de 10 paquetes
     * 2. Crea 1 Generador con velocidad configurable
     * 3. Crea 2 Procesadores con velocidades diferentes
     * 4. Inicia todos los hilos
     * 5. Espera a que termine el generador
     * 6. Muestra estadisticas finales
     * 7. Interrumpe los procesadores
     * 
     * @param velocidadGenerador Milisegundos entre generaciones (ms)
     * @param cantidadPaquetes Numero total de paquetes a generar
     * @throws InterruptedException si el hilo principal es interrumpido
     */
    public static void ejecutarSimulacion(int velocidadGenerador, int cantidadPaquetes) 
            throws InterruptedException {
        
        // ============================================================
        // PASO 1: CREAR LA COLA COMPARTIDA
        // ============================================================
        ColaPaquetes cola = new ColaPaquetes(10);

        // ============================================================
        // PASO 2: CREAR EL GENERADOR CON VELOCIDAD CONFIGURADA
        // ============================================================
        Generador generador = new Generador(cola, velocidadGenerador, cantidadPaquetes);

        // ============================================================
        // PASO 3: CREAR DOS PROCESADORES CON VELOCIDADES DIFERENTES
        // ============================================================
        // Procesador 1: Transmite mas rapido (400ms por paquete)
        Procesador p1 = new Procesador(cola, "Procesador 1", 400);
        
        // Procesador 2: Transmite un poco mas lento (350ms por paquete)
        Procesador p2 = new Procesador(cola, "Procesador 2", 350);

        // ============================================================
        // PASO 4: INICIAR LOS TRES HILOS EN PARALELO
        // ============================================================
        generador.start();
        p1.start();
        p2.start();

        // ============================================================
        // PASO 5: ESPERAR A QUE TERMINE EL GENERADOR
        // ============================================================
        // join() espera a que el hilo termuine antes de continuar
        generador.join();

        // ============================================================
        // PASO 6: ESPERAR UN POCO MAS PARA QUE PROCESEN LOS PAQUETES RESTANTES
        // ============================================================
        Thread.sleep(2000);

        // ============================================================
        // PASO 7: MOSTRAR ESTADISTICAS FINALES
        // ============================================================
        cola.mostrarEstadisticas();

        // ============================================================
        // PASO 8: INTERRUMPIR LOS PROCESADORES (TERMINE LA SIMULACION)
        // ============================================================
        p1.interrupt();
        p2.interrupt();
    }
}

/*
 * ============================================================================
 * EXPLICACION COMPLETA DE LA SIMULACION:
 * ============================================================================
 * 
 * 1. CONCEPTOS GENERALES:
 *    - SimulacionRed es el ORQUESTADOR que controla todo
 *    - main() es el punto de entrada que ejeucta las 3 pruebas
 *    - ejecutarSimulacion() es el metodo que realiza 1 prueba
 * 
 * 2. LOS 3 HILOS PRINCIPALES:
 *    a) GENERADOR (1 hilo):
 *       - Produce paquetes a velocidad configurable
 *       - Velocidad se simula con Thread.sleep()
 *       - Se puede bloquear si la cola esta llena
 * 
 *    b) PROCESADOR 1 (1 hilo):
 *       - Transmite cada paquete en 400ms
 *       - Se puede bloquear si la cola esta vacia
 * 
 *    c) PROCESADOR 2 (1 hilo):
 *       - Transmite cada paquete en 350ms
 *       - Se puede bloquear si la cola esta vacia
 * 
 * 3. LAS 3 PRUEBAS:
 * 
 *    PRUEBA 1: Generador RAPIDO (50ms)
 *    - Genera paquete cada 50ms = 20 paquetes/seg
 *    - Los 2 procesadores juntos = 5.7 paquetes/seg (350+400ms)/2
 *    - RESULTADO: Generador >>>> Procesadores
 *    - ESPERADO: Alto bloqueo del generador (cola llena)
 *
 *    PRUEBA 2: Generador NORMAL (300ms)
 *    - Genera paquete cada 300ms = 3.3 paquetes/seg
 *    - Los 2 procesadores juntos = 5.7 paquetes/seg
 *    - RESULTADO: Generador < Procesadores
 *    - ESPERADO: Bajo bloqueo, procesadores esperan cola vacia
 *
 *    PRUEBA 3: Generador LENTO (800ms)
 *    - Genera paquete cada 800ms = 1.25 paquetes/seg
 *    - Los 2 procesadores juntos = 5.7 paquetes/seg
 *    - RESULTADO: Generador <<< Procesadores
 *    - ESPERADO: Procesadores parados esperando paquetes
 * 
 * 4. FLUJO DE EJECUCION TEMPORAL:
 *
 *    Inicio:               Todos los hilos comienzan simultaneamente
 *                          |
 *    Generador ejecuta:    Produce paquetes a su velocidad
 *    Procesadores ejecutan: Toman paquetes de la cola
 *                          |
 *    Sincronizacion:       wait() y notifyAll() coordinan todo
 *                          |
 *    Fin Generador:        Cuando genera el ultimo paquete
 *                          |
 *    Esperar 2 segundos:   Los procesadores terminan los pendientes
 *                          |
 *    Estadisticas:         Mostrar cuantos bloqueios hubo
 *                          |
 *    Interrumpir:          Finalizar los procesadores
 * 
 * 5. JOIN() Y SINCRONIZACION:
 *    - start() inicia un hilo
 *    - join()  espera a que termine
 *    - synchronized en ColaPaquetes controla acceso a cola
 *    - wait()/notifyAll() coordinan entre generador y procesadores
 * 
 * 6. ESTADISTICAS IMPORTANTES:
 *    - bloqueosTotalesGenerador: tiempo que espero el generador
 *    - bloqueosTotalesProcesador: tiempo que esperaron procesadores
 *    - Si es alto = el sistema esta desbalanceado
 *    - Si es bajo = el sistema funciona bien
 * 
 * RESUMEN:
 *    Esta simulacion demuestra:
 *    - Como multiples hilos comparten un recurso (la cola)
 *    - Como evitar deadlocks con sincronizacion adecuada
 *    - Como analizar el rendimiento midiendo bloqueos
 *    - La importancia del balance entre productores y consumidores
 * ============================================================================
 */
