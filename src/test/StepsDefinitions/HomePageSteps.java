


public class HomePageSteps {

    private static void login(Webdriver driver) {
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("l.mourac5@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("lucasloko");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }

    private static void validarCabecalho() {
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("l.mourac5@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("lucasloko");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }

    private static void comprarCoisas() {
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("l.mourac5@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("lucasloko");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }
@Given("Executar função Testar Scenario 1 E2E")
    static void testarScenario1E2e() {
        login();

        validarCabecalho();

        comprarCoisas();
    }


}
