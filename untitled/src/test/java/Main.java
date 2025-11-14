

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Main {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void fillFormTest() {
        driver.get("https://demoqa.com/automation-practice-form");


        driver.findElement(By.id("firstName")).sendKeys("nini");
        driver.findElement(By.id("lastName")).sendKeys("ruadze");
        driver.findElement(By.id("userEmail")).sendKeys("ninirua@.com");


        driver.findElement(By.cssSelector("label[for='gender-radio-2']")).click();


        driver.findElement(By.id("userNumber")).sendKeys("555123456");


        driver.findElement(By.id("dateOfBirthInput")).click();
        driver.findElement(By.className("react-datepicker__year-select")).sendKeys("2004");
        driver.findElement(By.className("react-datepicker__month-select")).sendKeys("october");
        driver.findElement(By.xpath("//div[text()='15']")).click();


        WebElement subject = driver.findElement(By.id("subjectsInput"));
        subject.sendKeys("Maths");
        subject.sendKeys(Keys.ENTER);


        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();


        driver.findElement(By.id("currentAddress")).sendKeys("Tbilisi, Georgia");


        WebElement stateInput = driver.findElement(By.id("react-select-3-input"));
        stateInput.sendKeys("NCR");
        stateInput.sendKeys(Keys.ENTER);


        WebElement cityInput = driver.findElement(By.id("react-select-4-input"));
        cityInput.sendKeys("Delhi");
        cityInput.sendKeys(Keys.ENTER);


        driver.findElement(By.id("submit")).click();

        Assert.assertEquals(getValue("Student Name"), "nini ruadze");
        Assert.assertEquals(getValue("Student Email"), "ninirua@gmail.com");
        Assert.assertEquals(getValue("Gender"), "Female");
        Assert.assertEquals(getValue("Mobile"), "555123456");
        Assert.assertEquals(getValue("Date of Birth"), "15 october,2004");
        Assert.assertTrue(getValue("Subjects").contains("Maths"));
        Assert.assertTrue(getValue("Hobbies").contains("Sports"));
        Assert.assertEquals(getValue("Address"), "Tbilisi, Georgia");
        Assert.assertEquals(getValue("State and City"), "NCR Delhi");

        // Close popup
        driver.findElement(By.id("closeLargeModal")).click();
    }


    private String getValue(String label) {
        return driver.findElement(
                By.xpath("//td[text()='" + label + "']/following-sibling::td")
        ).getText();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
