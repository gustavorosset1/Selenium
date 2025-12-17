package DAY2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestCase8 {

    public static void main(String[] args) throws InterruptedException {

    WebDriver driver = new ChromeDriver();
    driver.get("https://automationexercise.com/");

    boolean home = driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed();
    System.out.println("Home page está visivel? " + home);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/products']"))).click();

    boolean produto = driver.findElement(By.xpath("//h2[normalize-space()='All Products']")).isDisplayed();
    System.out.println("All products, está visivel? " + produto);

    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement produto1 = wait1.until(
            ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//a[@href='/product_details/1']")
            )
    );

    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].scrollIntoView({block:'center'});", produto1);

    Thread.sleep(300);

    js.executeScript("arguments[0].click();", produto1);

    boolean nome = driver.findElement(By.xpath("//h2[normalize-space()='Blue Top']")).isDisplayed();
    System.out.println("O nome esta visivel? " + nome );

    boolean preço = driver.findElement(By.xpath("//span[normalize-space()='Rs. 500']")).isDisplayed();
    System.out.println("Preço está visivel? " + preço);

    boolean categoria = driver.findElement(By.xpath("//p[normalize-space()='Category: Women > Tops']")).isDisplayed();
    System.out.println("A categoria esta Visivel? " + categoria );

    boolean disponibilidade = driver.findElement(By.xpath("//b[normalize-space()='Availability:']")).isDisplayed();
    System.out.println("A disponibilidade esta visivel? " + disponibilidade);

    boolean condicao = driver.findElement(By.xpath("//b[normalize-space()='Condition:']")).isDisplayed();
    System.out.println("A condicao está visivel? " + condicao);

    boolean marca = driver.findElement(By.xpath("//b[normalize-space()='Brand:']")).isDisplayed();
    System.out.println("A marca esta visivel? " + marca);








}
}
