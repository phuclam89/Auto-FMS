package JobOrder;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class JobOrderRate extends BaseTest{
    ElementJO elementJO = new ElementJO(driver);
    ElementJOBtn elementJOBtn = new ElementJOBtn(driver);
    WebDriverWait wait;
    JobOrderDetails details;
    @BeforeMethod
    public void tabRate(String jobno){
        List<WebElement> Elements;
        Elements = driver.findElements(By.xpath("//span[@style= 'font-family: Roboto; font-size: 16px; font-weight: 500; color: rgb(0, 0, 0); user-select: text;' and text()='Sales']"));
        if (Elements.size() != 0) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), '" + jobno + "')]"))).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id = 'code' and @value ='" + jobno + "']")));
        if (JOController.JOStatus().equals("Draft")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()= 'Rate']")));
            elementJO.getRatetab().click();
        }
    }
    @Test
    public void CreateSellingRate(){
    elementJOBtn.getBtn_add_rate().click();
    }
}
