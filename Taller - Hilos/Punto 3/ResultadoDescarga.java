/**
 * CLASE: ResultadoDescarga
 *
 * Representa el resultado de una descarga (secuencial o paralela).
 * Guarda el tiempo total, el tamano procesado y el contenido simulado.
 */
public class ResultadoDescarga {

    private final String modo;
    private final String nombreArchivo;
    private final int tamanoArchivoMb;
    private final long tiempoTotalMs;
    private final String contenidoFinal;

    public ResultadoDescarga(String modo, String nombreArchivo, int tamanoArchivoMb,
            long tiempoTotalMs, String contenidoFinal) {
        this.modo = modo;
        this.nombreArchivo = nombreArchivo;
        this.tamanoArchivoMb = tamanoArchivoMb;
        this.tiempoTotalMs = tiempoTotalMs;
        this.contenidoFinal = contenidoFinal;
    }

    public String getModo() {
        return modo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public int getTamanoArchivoMb() {
        return tamanoArchivoMb;
    }

    public long getTiempoTotalMs() {
        return tiempoTotalMs;
    }

    public String getContenidoFinal() {
        return contenidoFinal;
    }
}

/*
 * EXPLICACION ESPECIFICA:
 * 1) Esta clase es un contenedor de resultados.
 * 2) No crea hilos ni sincroniza; solo guarda datos de salida.
 * 3) Se usa para comparar de forma limpia ambos modos de descarga:
 *    - modo secuencial
 *    - modo paralelo
 * 4) El campo contenidoFinal simula el archivo ya ensamblado.
 */
