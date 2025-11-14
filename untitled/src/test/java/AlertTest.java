

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AlertTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void alertTextboxTest() throws InterruptedException {

        driver.get("https://demo.automationtesting.in/Alerts.html");

        driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();

        Thread.sleep(5000);
        driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]")).click();


        Alert promptAlert = driver.switchTo().alert();



        String fullName = "nini ruadze";
        promptAlert.sendKeys(fullName);

        promptAlert.accept();

        String result = driver.findElement(By.id("demo1")).getText();

        Assert.assertTrue(result.contains(fullName),
                "Expected text to contain: " + fullName);

    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
