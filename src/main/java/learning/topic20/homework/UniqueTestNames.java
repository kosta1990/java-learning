package learning.topic20.homework;

import java.util.ArrayList;
import java.util.Collections;

public class UniqueTestNames {
    ArrayList<String> abc (String ... testNames){
        ArrayList <String> sortedList = new ArrayList<>();
        for(String a : testNames){
            if(!sortedList.contains(a)){
                sortedList.add(a);
            }
        }
        Collections.sort(sortedList);
        IO.println(sortedList);
        return sortedList;
    }
    void main (){
        abc("Login", "Checkout", "Login", "Logout", "Checkout");
    }
}
