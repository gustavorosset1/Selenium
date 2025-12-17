package DAY2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ../../Locators/Locators
import java.time.Duration;

public class TestCase10 {
    public static void main(String[] args){
        static final Locators qualquer = new Locators();

        driver.findElement(By.xpath(qualquer.nameInput)).click();
        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");

        boolean home = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
        System.out.println("home page esta visivel? " + home);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight * 0.9);");

        boolean subscription = driver.findElement(By.xpath("//h2[normalize-space()='Subscription']")).isDisplayed();
        System.out.println("Subscription está visivel? " + subscription);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='susbscribe_email']"))).sendKeys("l.mourac1@gmail.com");

        driver.findElement(By.xpath("//button[@id='subscribe']")).click();

        boolean success = driver.findElement(By.xpath("//div[@class='alert-success alert']")).isDisplayed();
        System.out.println("You have been successfully subscribed! está visivel? " + success);














    }
}
