package learning.topic20.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Practice20Part3 {
    void main(String[] args){
        // Проверка наличия обязательных полей в ответе API
        List<String> actualFields = List.of("id", "name", "email", "role");
        List<String> requiredFields = List.of("name", "email", "id");
        IO.println(actualFields.containsAll(requiredFields));
        ArrayList<String> extraFields = new ArrayList<>(actualFields);
        extraFields.removeAll(requiredFields);
        IO.println(extraFields);
        List<String> requestedFields = List.of("email", "phone", "id");
        ArrayList <String> commonFields = new ArrayList<>(actualFields);
        commonFields.retainAll(requestedFields);
        IO.println(commonFields);
        IO.println(actualFields.subList(1, 3));
        String[] arr1 = actualFields.toArray(new String[0]);
        arr1[0] = "userId";
        IO.println(Arrays.toString(arr1));
        IO.println(actualFields);
    }
}
