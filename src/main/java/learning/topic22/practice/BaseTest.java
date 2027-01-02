package learning.topic22.practice;

public class BaseTest {
    protected String baseUrl;

    public BaseTest(String baseUrl){
        this.baseUrl = baseUrl;
        IO.println("BaseTest constructor");
    }

    public void setUp(){
        IO.println("Test preparation");
    }
}