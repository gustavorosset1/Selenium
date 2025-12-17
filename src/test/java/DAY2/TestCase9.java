package DAY2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestCase9 {
    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");

        boolean home = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
        System.out.println("A home page esta visivel? " + home);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/products']"))).click();

        boolean products = driver.findElement(By.xpath("//h2[normalize-space()='All Products']")).isDisplayed();
        System.out.println("All products está visivel? " + products);

        driver.findElement(By.xpath("//input[@id='search_product']")).sendKeys("men Tshirt");
        driver.findElement(By.xpath("//button[@id='submit_search']")).click();

        boolean resultado = driver.findElement(By.xpath("//div[@class='productinfo text-center']//p[contains(text(),'Men Tshirt')]")).isDisplayed();
        System.out.println("A busca deu o resultado esperado? " + resultado);





    }
}
