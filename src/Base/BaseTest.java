package Base;

import Login.Elementlogin;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected static ChromeDriver driver;

    @BeforeClass
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--auto-open-devtools-for-tabs");
        driver = new ChromeDriver(options);
        driver.get("https://demo.apollogix-staging.site/");
        driver.manage().window().maximize();

        Elementlogin Elogin = new Elementlogin(driver);
        Elogin.getEmail().sendKeys("phuc@apollogix.com");
        Elogin.getPassword().sendKeys("1");
        Elogin.getBtn_submit().click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement btnChoose = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Choose']/parent::button"))
        );
        btnChoose.click();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public ChromeDriver getDriver() {
        return driver;
    }
}