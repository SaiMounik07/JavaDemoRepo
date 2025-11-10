package service;

public class FirstFor implements Runnable {
    public void run(){
        for(int i=0;i<=100;i++){
            System.out.println("FirstFor Thread: "+i);
        }
    }

}
