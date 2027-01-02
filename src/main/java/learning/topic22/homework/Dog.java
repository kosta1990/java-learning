package learning.topic22.homework;

public class Dog extends Pet{
    public Dog (String name){
        this.name = name;
        IO.println("I am dog and my name is: " + name);
    }

    public void play(){
        IO.println("Dog plays");
    }
}
