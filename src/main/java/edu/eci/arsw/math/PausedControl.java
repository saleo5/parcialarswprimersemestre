package edu.eci.arsw.math;

public class PausedControl {
    private volatile boolean paused = false;

    public synchronized void pause(){
        paused = false;
    }

    public synchronized void resume (){
        paused = false;
        notifyAll();
    }

    public synchronized void checkPause(){
        while(paused){
            try {
                wait();
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean isPaused(){return paused;}
}
