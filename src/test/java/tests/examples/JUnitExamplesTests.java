package tests.examples;

import org.junit.jupiter.api.*;

public class JUnitExamplesTests {
    @BeforeAll
    static void startup(){
        System.out.println("tests started");
    }
    @AfterAll
    static void teardown(){
        System.out.println("tests ended");
    }
    @BeforeEach
    void startBrowser(){
        System.out.println("- Starting Browser");
    }
    @AfterEach
    void stopBrowser(){
        System.out.println("- Browser Stopped");
    }
    @Test
    void firstTests(){
        System.out.println("- - First test");
    }
    @Test
    void secondTests(){
        System.out.println("- - Second test");
    }
}
