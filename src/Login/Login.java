package Login;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static java.lang.Thread.sleep;

public class Login {

    private ChromeDriver driver;

    @BeforeMethod
    public void Open() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://demo.apollogix-staging.site/");
        driver.manage().window().maximize();
        Thread.sleep(500);
    }


    @AfterMethod
    public void Close() throws InterruptedException {
        sleep(1000);
        driver.quit();
    }

    @Test
    public void LoginSuccess() throws InterruptedException {
        Elementlogin Elogin = new Elementlogin(driver);
        Elogin.getEmail().sendKeys("phuc@apollogix.com");
        Elogin.getPassword().sendKeys("1");
        Elogin.getBtn_submit().click();
        Thread.sleep(1000);
        WebElement btn_choose_branch = driver.findElement(By.xpath("//span[text()='Choose']/parent::button"));
        btn_choose_branch.click();
    }

    @Test
    public void LoginWrongPass(){
        Elementlogin Elogin = new Elementlogin(driver);
        Elogin.getEmail().sendKeys("phuc@apollogix.com");
        Elogin.getPassword().sendKeys("2");
        Elogin.getBtn_submit().click();
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'Toastify__toast-body')]")));
        Assert.assertEquals(toast.getText(),"The email or password you entered is incorrect");
    }

    @Test
    public void LoginWrongEmail(){
        Elementlogin Elogin = new Elementlogin(driver);
        Elogin.getEmail().sendKeys("undefind@apollogix.com");
        Elogin.getPassword().sendKeys("1");
        Elogin.getBtn_submit().click();
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'Toastify__toast-body')]")));
        Assert.assertEquals(toast.getText(),"Account not found");
    }

//    @Test
//    public void Test02(){
//        System.out.println("Test02");
//    }
}
