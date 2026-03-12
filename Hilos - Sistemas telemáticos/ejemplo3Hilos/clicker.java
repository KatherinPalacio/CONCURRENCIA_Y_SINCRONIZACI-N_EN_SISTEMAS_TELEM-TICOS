package ejemplo3Hilos;

class Clicker implements Runnable {
    int click = 0;
    private boolean running = true;

    public void run() {
        while (running)
            click++;
    } //run

    public void stop() {
    running = false;
    }//stop
    
}//Clicker
