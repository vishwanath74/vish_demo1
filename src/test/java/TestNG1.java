import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNG1 {

    @BeforeMethod
    void setup(){
        System.out.println("BeforeMethod");
    }
    @Test
    void test(){
        System.out.println("Test");
    }
    @AfterMethod
    void TearDown(){
        System.out.println("After Method");
    }
    @BeforeMethod
    void for_Branch(){
        System.out.println("to check for new branch creation");
    }


}
