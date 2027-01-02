package learning.topic22.practice;

public class ApiTest extends BaseTest {
    public ApiTest (){
        super("https://api.example.com");
        IO.println("ApiTest constructor");
    }
    public static void main(String[] args){
        ApiTest a1 = new ApiTest();
        a1.setUp();
        IO.println(a1.baseUrl);
    }
}
