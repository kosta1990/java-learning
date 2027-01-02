package learning.topic22.homework;

public class Cat extends Pet{
    public Cat (String name){
        this.name = name;
        IO.println("I am cat and my name is: " + name);
    }
    public void sleep(){
        IO.println("Cat sleeps");
    }
}
