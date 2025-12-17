package DAY1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 Test Case

 1- Launch Browser
 2- open URL https://demo.opencart.com
 3- Validate tittle should be "Automation Exercise"
 4- closer browser
*/
public class FirstTastCase {
    public static void main(String[] args) {

// 1- Launch browser
        WebDriver driver = new ChromeDriver();

// 2- Open Url http://automationexercise.com'

        driver.get("https://automationexercise.com/");

//  3- Validate tittle should be "Automation Exercise"

        String act_tittle= driver.getTitle();

        if (act_tittle.equals("Automation Exercise"))
        {
            System.out.println("Tested Pass");
        }
        else
        {
            System.out.println("Test Failed");
        }
        // 4- close browser

        driver.close();





    }
}
