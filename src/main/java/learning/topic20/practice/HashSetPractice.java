package learning.topic20.practice;

import java.util.HashSet;

public class HashSetPractice {
    void main(){
        String[] failedTests = {"Login", "Checkout", "Login", "Search", "Login", "Checkout"};
        HashSet <String> uniqueTests = new HashSet<>();
        HashSet<String> duplicateTests = new HashSet<>();
        for (String test : failedTests){
            if(!uniqueTests.add(test)){
                duplicateTests.add(test);
            }
        }
        IO.println(uniqueTests);
        IO.println(uniqueTests.size());
        IO.println(duplicateTests);

        HashSet <String> singleFailures = new HashSet<>(uniqueTests);
        singleFailures.removeAll(duplicateTests);
        IO.println(singleFailures);
    }
}
