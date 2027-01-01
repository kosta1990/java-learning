package learning.topic19.practice;

public class Practice19 {
    void printTests(String... testNames) {
        // Выведи каждое название через foreach
        for(String testName : testNames){
            IO.println(testName);
        }
    }
    int sum(int... numbers) {
        // Верни сумму переданных чисел, используя foreach
        int sum = 0;
        for(int number : numbers){
            sum += number;
        }
            return sum;
    }
    void main() {
        printTests("Login");
        printTests("Checkout", "Logout");
        printTests();

        String[] names = {"Search", "Payment"};
        printTests(names);

        IO.println(sum(1, 2, 3));
        IO.println(sum());
    }
}
