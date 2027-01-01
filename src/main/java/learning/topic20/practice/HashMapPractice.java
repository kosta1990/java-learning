package learning.topic20.practice;

import java.util.HashMap;
import java.util.Map;

public class HashMapPractice {
    void main() {
        HashMap<String, String> queryParams = new HashMap<>();
        queryParams.put("page", "1");
        queryParams.put("limit", "10");
        queryParams.put("role", "admin");
        queryParams.put("status", "active");

        queryParams.put("limit", "50");
        queryParams.remove("status");
        IO.println(queryParams);
        IO.println(queryParams.size());
        IO.println(queryParams.containsKey("status"));
        for (String key : queryParams.keySet()) {
            IO.println(key + " = " + queryParams.get(key));
        }

        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            IO.println(entry.getKey() + " = " + entry.getValue());
        }

        String[] failedTests = {"Login", "Checkout", "Login", "Search", "Login", "Checkout"};
        HashMap<String, Integer> failureCount = new HashMap<>();
        for(String test : failedTests){
            int count = failureCount.getOrDefault(test, 0);
            count++;
            failureCount.put(test, count);
        }
        IO.println(failureCount);
        for (Map.Entry<String, Integer> entry : failureCount.entrySet()){
            if(entry.getValue() > 1){
                IO.println(entry.getKey() + " = " + entry.getValue());
            }
        }
    }
}
