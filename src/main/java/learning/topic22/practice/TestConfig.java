package learning.topic22.practice;

/*
 * Тема 22. Инкапсуляция.
 * Контролируем доступ к настройкам автотестов.
 */

public class TestConfig {
    private int retryCount;

    public int getRetryCount(){
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        if(retryCount>=0 && retryCount<=5){
            this.retryCount = retryCount;
        } else {
            IO.println("Invalid retry count");
        }
    }
}

class TestConfigTest {
    void main(){
        TestConfig tc1 = new TestConfig();
        tc1.setRetryCount(3);
        IO.println(tc1.getRetryCount());
        tc1.setRetryCount(7);
        IO.println(tc1.getRetryCount());
    }
}
