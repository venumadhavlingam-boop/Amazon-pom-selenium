package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import utilities.Driver;


public class BaseTest {


    @BeforeEach
    public void beforeMethod(){
        System.out.print("before method");
    }

    @AfterEach
    public void killDriver(){
        Driver.closeDriver();
    }
}