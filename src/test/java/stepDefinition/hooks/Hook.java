package stepDefinition.hooks;

import browser.BrowserManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

public class Hook {

    private final BrowserManager browserManager;

    public Hook(BrowserManager browserManager){
        this.browserManager = browserManager;

    }

    //Runs before all tests start
    @BeforeAll
    public static  void beforeAll(){
        System.out.println("\nExecuting test suite...");
    }

    //Runs after all tests start
    @AfterAll
    public  static void afterAll(){
        System.out.println("\n Finished executing the test suite");
    }

    //Runs before each test
    @Before
    public void setUp(){
        browserManager.setUp();
    }

    //Runs after each test (Scenario)
    @After
    public void tearDown(){
        browserManager.tearDown();
    }
}
