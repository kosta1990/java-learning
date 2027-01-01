package learning.topic20.practice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/*
 * Тема 20. Создание ArrayList.
 * Добавление элементов и получение их по индексу.
 */

public class Practice20 {
    void main(){
        ArrayList <String> testNames = new ArrayList<>();
        testNames.add("Login");
        testNames.add("Checkout");
        testNames.add("Logout");
        IO.println(testNames);
        IO.println(testNames.get(1));
        IO.println(testNames.size());
        testNames.set(1, "Payment");
        testNames.remove("Logout");
        testNames.add(0, "Profile");
        IO.println(testNames);
        IO.println(testNames.contains("Login"));
        IO.println(testNames.contains("Logout"));
        IO.println(testNames.indexOf("Payment"));
        IO.println(testNames.indexOf("Logout"));

        String[] newTests = {"Login", "Checkout", "Payment", "Search", "Checkout"};
        for (String s : newTests){
            if(!testNames.contains(s)){
                testNames.add(s);
            }
        }
        IO.println(testNames);

        Iterator <String> iterator = testNames.iterator();
        while(iterator.hasNext()){
            if (iterator.next().startsWith("P")){
                iterator.remove();
            }
        }
        testNames.add("Registration");
        testNames.add("Authorization");
        Collections.sort(testNames);
        for (String s : testNames){
            IO.println(s);
        }
    }
}
