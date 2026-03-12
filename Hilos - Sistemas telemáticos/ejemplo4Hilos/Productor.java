package ejemplo4Hilos;

public class Productor extends Thread {
    private Contenedor contenedor;
    
    public Productor (Contenedor c) {
        contenedor = c;
    }
    
    public void run() {
        for (int i = 0; i < 10; i++) {
            contenedor.put(i);
            System.out.println("Productor. put: " + i);
        }//for
    }//run
}//productor
