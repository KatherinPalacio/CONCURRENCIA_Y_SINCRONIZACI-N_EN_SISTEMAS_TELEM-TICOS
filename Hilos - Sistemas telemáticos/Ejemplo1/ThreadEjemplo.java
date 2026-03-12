package Ejemplo1;

public class ThreadEjemplo extends Thread {

    //Constructor
    public ThreadEjemplo(String str) {
        super(str);
    }
    
    //run
    public void run() {
        for (int i = 0; i < 10 ; i++)
            System.out.println(i + " " + getName());
        
        System.out.println("Termina thread " + getName());
    }//run
    
    public static void main(String[] args) {
        
        new ThreadEjemplo("Pepe").start();
        new ThreadEjemplo("Juan").start();
        
        System.out.println("Termina thread main");
    }//main

}//ThreadEjemplo
