package learning.topic19.practice;

import java.util.Arrays;

public class ArrayReview {
    void main() {
        int[] numbers = {4, 7, 2};
        int summ = 0;
        for (int number : numbers) {
            if (number > 3) {
                summ += number;
            }
        }
        IO.println(summ);

        int[] numbers1 = {-4, -7, -2};
        int max = numbers1[0];
        for (int number : numbers1) {
            if (number > max) {
                max = number;
            }
        }
        IO.println(max);

        String[] testNames = {"Login", "Checkout", "Login", "Logout"};
        for (int i = 0; i < testNames.length; i++) {
            if (testNames[i].equals("Login")) {
                testNames[i] = "LoginV2";
            }
        }
        IO.println(Arrays.toString(testNames));

        int[] statusCodes = {200, 500, 404, 200, 503};
//        Нужно получить массив индексов элементов с кодом 400 или выше. Исходный массив оставь без изменений.
//        1. Через foreach посчитай, сколько кодов подходят. Это будет длина нового массива failedIndexes.
//        2. Через обычный for найди позиции этих кодов и запиши их в failedIndexes.
//                Подсказка: i — позиция в исходном массиве. Для записи в новый массив понадобится отдельный счётчик, начинающийся с 0.
        int index = 0;
        for (int code : statusCodes) {
            if (code >= 400) {
                index++;
            }
        }
        int[] failedIndexes = new int[index];
        int a = 0;
        for (int i = 0; i < statusCodes.length; i++) {
            if (statusCodes[i] >= 400) {
                failedIndexes[a] = i;
                a++;
            }
        }
        IO.println(Arrays.toString(failedIndexes));

        String[] browsers = {"Chrome", "Firefox"};
        String[] pages = {"Login", "Checkout"};
        int runCount = 0;
        int skippedCount = 0;
        int totalCount = 0;
        for (String browser : browsers) {
            for (String page : pages) {
                totalCount++;
                if(browser.equals("Firefox") && page.equals("Checkout")){
                    skippedCount++;
                    IO.println("Skipped: " + browser + " -> " + page);
                } else {
                    runCount++;
                    IO.println("Test " + runCount + ": " + browser + " -> " + page);
                }
            }
        }
        IO.println("Total: " + totalCount + ", Run: " + runCount + ", Skipped:" + skippedCount);

        String[] testIds = {"TC-1", "TC-2", "TC-3", "TC-2"};
        for(int i = 0; i < testIds.length; i++){
            for(int j = i + 1; j < testIds.length; j++){
                if (testIds[i].equals(testIds[j])){
                    IO.println("Duplicate: " + testIds[i] + " (indexes " + i + " and " + j + ")"); //Duplicate: TC-2 (indexes 1 and 3)
                }
            }
        }
    }
}

