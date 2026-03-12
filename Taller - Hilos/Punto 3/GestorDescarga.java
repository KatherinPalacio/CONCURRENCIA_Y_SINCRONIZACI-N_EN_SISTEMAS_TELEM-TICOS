import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * CLASE: GestorDescarga
 *
 * Orquesta las descargas secuencial y paralela.
 * Tambien ensambla el archivo final al completar las partes.
 */
public class GestorDescarga {

    private static final int PARTES = 4;
    private final Random random = new Random();

    /**
     * Descarga secuencial: se procesan las 4 partes una por una.
     */
    public ResultadoDescarga descargarSecuencial(String nombreArchivo, int tamanoArchivoMb, int msPorMb) {
        long inicio = System.nanoTime();

        int[] tamanos = dividirEnPartes(tamanoArchivoMb, PARTES);
        StringBuilder contenidoFinal = new StringBuilder();

        for (int i = 0; i < tamanos.length; i++) {
            int indice = i + 1;
            int descargado = 0;

            while (descargado < tamanos[i]) {
                int restante = tamanos[i] - descargado;
                int bloque = Math.min(5, restante);

                try {
                    Thread.sleep((long) bloque * msPorMb + random.nextInt(20));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }

                descargado += bloque;
                System.out.println("[SECUENCIAL - PARTE " + indice + "] "
                        + descargado + "/" + tamanos[i] + " MB");
                contenidoFinal.append("[S").append(indice).append(":").append(bloque).append("MB]");
            }
        }

        long totalMs = (System.nanoTime() - inicio) / 1_000_000;
        return new ResultadoDescarga("SECUENCIAL", nombreArchivo, tamanoArchivoMb, totalMs,
                contenidoFinal.toString());
    }

    /**
     * Descarga paralela: 4 hilos descargan en simultaneo y luego se ensambla.
     */
    public ResultadoDescarga descargarParalela(String nombreArchivo, int tamanoArchivoMb, int msPorMb) {
        long inicio = System.nanoTime();

        int[] tamanos = dividirEnPartes(tamanoArchivoMb, PARTES);
        List<SegmentoDescarga> hilos = new ArrayList<>();

        for (int i = 0; i < tamanos.length; i++) {
            SegmentoDescarga segmento = new SegmentoDescarga(i + 1, tamanos[i], msPorMb);
            hilos.add(segmento);
            segmento.start();
        }

        for (SegmentoDescarga hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        String contenidoEnsamblado = ensamblarArchivo(hilos);
        long totalMs = (System.nanoTime() - inicio) / 1_000_000;

        return new ResultadoDescarga("PARALELA", nombreArchivo, tamanoArchivoMb, totalMs,
                contenidoEnsamblado);
    }

    /**
     * Divide el archivo total en N partes lo mas balanceadas posible.
     */
    private int[] dividirEnPartes(int totalMb, int partes) {
        int[] resultado = new int[partes];
        int base = totalMb / partes;
        int residuo = totalMb % partes;

        for (int i = 0; i < partes; i++) {
            resultado[i] = base + (i < residuo ? 1 : 0);
        }

        return resultado;
    }

    /**
     * Ensambla el archivo respetando el orden de segmentos 1..4.
     */
    private String ensamblarArchivo(List<SegmentoDescarga> segmentos) {
        segmentos.sort(Comparator.comparingInt(SegmentoDescarga::getIndiceSegmento));

        StringBuilder archivoFinal = new StringBuilder();
        for (SegmentoDescarga s : segmentos) {
            archivoFinal.append(s.getContenidoSegmento());
        }

        System.out.println("[ENSAMBLADO] Archivo reconstruido a partir de 4 partes.");
        return archivoFinal.toString();
    }
}

/*
 * EXPLICACION ESPECIFICA:
 * 1) descargarSecuencial():
 *    - Simula bajar parte 1, luego parte 2, luego 3 y luego 4.
 *    - El tiempo total es la suma de todas las partes.
 *
 * 2) descargarParalela():
 *    - Crea 4 hilos SegmentoDescarga.
 *    - Todos avanzan al mismo tiempo.
 *    - join() espera que todas las partes terminen antes de ensamblar.
 *
 * 3) ensamblarArchivo():
 *    - Ordena los segmentos por indice.
 *    - Concatena su contenido para reconstruir el archivo completo.
 *
 * 4) Impacto esperado:
 *    - Archivos grandes aprovechan mejor el paralelismo.
 *    - Archivos pequenos pueden mostrar poca mejora por overhead de hilos.
 */
