package learning.topic22.homework;

public class Pet extends Animal{
    String name;
    int tail = 1;
    int paw = 4;
    public Pet(){
        IO.println("I am pet");
        eyes = 2;
    }

    public void run(){
        IO.println("Pet runs");
    }
    public void jump(){
        IO.println("Pet jumps");
    }
}
