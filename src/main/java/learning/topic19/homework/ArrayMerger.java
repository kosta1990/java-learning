package learning.topic19.homework;

import java.util.Arrays;

public class ArrayMerger {
    String[] abc(String[]... arrays) {
        // Объединение массивов
        int totalLength = 0;
        for(String[] array : arrays){
            totalLength += array.length;
        }
        String[] result = new String[totalLength];
        int index = 0;
        for(String[] array : arrays){
            for(String element : array){
                result[index] = element;
                index++;
            }
        }
        return result;
    }
    void main(){
        String[] first = {"Login", "Logout"};
        String[] second = {"Checkout"};
        String[] third = {};
        String[] merged = abc(first, second, third);
        String[] excludedNames = {"Logout", "Checkout"};
        for(int i = 0; i < merged.length; i++){
            for(String name : excludedNames){
                if(merged[i].equals(name)){
                    merged[i] = null;
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(merged));


    }
}
