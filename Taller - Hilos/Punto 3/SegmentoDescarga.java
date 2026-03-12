import java.util.Random;

/**
 * CLASE: SegmentoDescarga
 *
 * Simula la descarga de una parte de un archivo en un hilo independiente.
 */
public class SegmentoDescarga extends Thread {

    private final int indiceSegmento;
    private final int tamanoSegmentoMb;
    private final int msPorMb;
    private final Random random = new Random();

    private String contenidoSegmento;
    private long tiempoSegmentoMs;

    public SegmentoDescarga(int indiceSegmento, int tamanoSegmentoMb, int msPorMb) {
        this.indiceSegmento = indiceSegmento;
        this.tamanoSegmentoMb = tamanoSegmentoMb;
        this.msPorMb = msPorMb;
        this.contenidoSegmento = "";
    }

    @Override
    public void run() {
        long inicio = System.nanoTime();

        int mbDescargados = 0;
        int bloqueMb = 5;
        StringBuilder bloqueContenido = new StringBuilder();

        while (mbDescargados < tamanoSegmentoMb) {
            int restante = tamanoSegmentoMb - mbDescargados;
            int actual = Math.min(bloqueMb, restante);

            try {
                // Simula latencia + transferencia por bloque.
                Thread.sleep((long) actual * msPorMb + random.nextInt(20));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            mbDescargados += actual;
            bloqueContenido.append("[S").append(indiceSegmento).append(":").append(actual).append("MB]");

            System.out.println("[PARTE " + indiceSegmento + "] progreso: "
                    + mbDescargados + "/" + tamanoSegmentoMb + " MB");
        }

        this.contenidoSegmento = bloqueContenido.toString();
        this.tiempoSegmentoMs = (System.nanoTime() - inicio) / 1_000_000;

        System.out.println("[PARTE " + indiceSegmento + "] completada en " + tiempoSegmentoMs + " ms");
    }

    public int getIndiceSegmento() {
        return indiceSegmento;
    }

    public String getContenidoSegmento() {
        return contenidoSegmento;
    }

    public long getTiempoSegmentoMs() {
        return tiempoSegmentoMs;
    }
}

/*
 * EXPLICACION ESPECIFICA:
 * 1) Cada objeto SegmentoDescarga representa una de las 4 partes del archivo.
 * 2) Como hereda de Thread, cada parte puede descargarse al mismo tiempo.
 * 3) run() simula descarga por bloques de 5 MB para mostrar progreso realista.
 * 4) Al final guarda:
 *    - contenidoSegmento (simulado)
 *    - tiempoSegmentoMs
 * 5) Si este hilo fuera el unico (sin paralelismo), seria descarga secuencial.
 */
