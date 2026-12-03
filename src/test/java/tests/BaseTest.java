package tests;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
    public static void main(String[] args) {
        // Selenium Manager automatically handles the ChromeDriver executable
        WebDriver driver = new ChromeDriver();
        
        driver.get("https://www.selenium.dev/");
        System.out.println("Page title is: " + driver.getTitle());
        
        driver.quit();
    }
}
