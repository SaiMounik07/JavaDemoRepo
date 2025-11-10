package service;

import model.Car;
import model.Product;

public class SecondFor extends Car implements Runnable  {

    public void run(){
        for(int i=101;i<=200;i++){
            System.out.println("SecondFor Thread: "+i);
        }
    }
}
