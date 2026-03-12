package ejemplo3Hilos;

public class HiloPri {
    public static void main(String[] args) {
        Clicker c1 = new Clicker();
        Clicker c2 = new Clicker();

        Thread hi = new Thread(c1);
        Thread lo = new Thread(c2);

        hi.setPriority(Thread.NORM_PRIORITY + 5); // Alta prioridad
        lo.setPriority(Thread.NORM_PRIORITY - 1); // Baja prioridad

        lo.start(); // iniciar hilo con baja prioridad
        hi.start(); // iniciar hilo con alta prioridad

        try {
        Thread.sleep(1); // Espera 1 segundo
        } catch (InterruptedException e) {
        System.out.println("Interrupción del hilo principal");
        }
        
        c1.stop(); // Detener hilo de alta prioridad
        c2.stop(); // Detener hilo de baja prioridad
    
        try {
        System.out.println("Espera la finalización de los hilos");
        hi.join();
        lo.join();
        } catch (InterruptedException e) {
        System.out.println("Captura la interrupción.");
        }
    
        System.out.println("Hilo con alta prioridad: " + c1.click);
        System.out.println("Hilo con baja prioridad: " + c2.click);
        }



}
