package Ejemplo2;

public class ThreadEjemplo2 implements Runnable {
    
    public void run(){
        for (int i = 0; i < 10 ; i++)
            System.out.println(i + " " + Thread.currentThread().getName());
        
        System.out.println("Termino" + Thread.currentThread().getName());
        System.out.println("Prioridad " + Thread.currentThread().getPriority());
    } //run

    public static void main(String[] args) {
        new Thread(new ThreadEjemplo2(), "Pepe").start();
        new Thread(new ThreadEjemplo2(), "Juan").start();      
        System.out.println("Termino todo");
    } //main

}//ThreadEjemplo3
    
