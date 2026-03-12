/**
 * CLASE: SimulacionDescargaSegmentada
 *
 * Ejecuta comparaciones entre descarga secuencial y descarga paralela
 * para distintos tamanos de archivo.
 */
public class SimulacionDescargaSegmentada {

    public static void main(String[] args) {
        GestorDescarga gestor = new GestorDescarga();

        // Tamano de archivo a evaluar (impacto del tamano).
        int[] tamanosMb = {40, 120, 300};

        // Costo por MB (simulado): mayor valor, red mas lenta.
        int msPorMb = 12;

        System.out.println("==============================================");
        System.out.println("SIMULACION: DESCARGA PARALELA SEGMENTADA");
        System.out.println("Partes: 4 hilos");
        System.out.println("==============================================\n");

        for (int tamano : tamanosMb) {
            System.out.println("\n----------------------------------------------");
            System.out.println("Archivo: video_" + tamano + "MB.bin");
            System.out.println("Tamano total: " + tamano + " MB");
            System.out.println("----------------------------------------------");

            ResultadoDescarga sec = gestor.descargarSecuencial("video_" + tamano + "MB.bin", tamano, msPorMb);
            ResultadoDescarga par = gestor.descargarParalela("video_" + tamano + "MB.bin", tamano, msPorMb);

            mostrarComparativa(sec, par);
        }

        System.out.println("\nSimulacion finalizada.");
    }

    private static void mostrarComparativa(ResultadoDescarga sec, ResultadoDescarga par) {
        long tiempoSec = sec.getTiempoTotalMs();
        long tiempoPar = par.getTiempoTotalMs();

        double mejoraPct = ((double) (tiempoSec - tiempoPar) / tiempoSec) * 100.0;
        double aceleracion = (double) tiempoSec / tiempoPar;

        System.out.println("\n[RESULTADOS]");
        System.out.println("Tiempo secuencial: " + tiempoSec + " ms");
        System.out.println("Tiempo paralelo:   " + tiempoPar + " ms");
        System.out.printf("Aceleracion (speedup): %.2fx%n", aceleracion);
        System.out.printf("Mejora porcentual: %.2f%%%n", mejoraPct);

        // Analisis puntual del impacto del tamano.
        if (sec.getTamanoArchivoMb() <= 50) {
            System.out.println("Analisis: archivo pequeno, el overhead de hilos puede reducir la ganancia.");
        } else if (sec.getTamanoArchivoMb() <= 150) {
            System.out.println("Analisis: archivo mediano, la descarga paralela suele mostrar mejora clara.");
        } else {
            System.out.println("Analisis: archivo grande, el paralelismo tiende a aprovecharse mejor.");
        }
    }
}

/*
 * EXPLICACION ESPECIFICA (PASO A PASO):
 * 1) main() define tres tamanos para evaluar el impacto del tamano del archivo.
 * 2) Para cada tamano ejecuta:
 *    a) descargaSecuencial
 *    b) descargaParalela
 * 3) mostrarComparativa() calcula:
 *    - tiempo en ms de ambos enfoques
 *    - speedup = tiempoSecuencial / tiempoParalelo
 *    - mejora porcentual
 * 4) Luego imprime una conclusion simple segun tamano (pequeno, mediano, grande).
 *
 * QUE PASA SI NO HAY PARALELISMO:
 * - Todo ocurre en un solo hilo y el tiempo crece casi linealmente con el tamano.
 *
 * QUE PASA CON PARALELISMO:
 * - Al dividir en 4 partes, el tiempo se acerca al de la parte mas lenta,
 *   no a la suma completa, por eso suele bajar bastante el tiempo total.
 */
