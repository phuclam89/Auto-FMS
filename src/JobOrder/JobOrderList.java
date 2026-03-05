package JobOrder;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class JobOrderList extends BaseTest {

    @BeforeClass
    public void GoJobOrderlist() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        WebElement DropSale = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Sales']")));
        DropSale.click();
        Thread.sleep(500);
        WebElement Joblist = driver.findElement(By.xpath("//div[text()='Job Order']/parent::a/parent::li"));
        Joblist.click();

        WebElement Col_Jo_No = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Job Order No.')]")));
        Assert.assertEquals(Col_Jo_No.getText(), "Job Order No.");
    }

    @Test
    public void JO1() throws InterruptedException {

    }


}
