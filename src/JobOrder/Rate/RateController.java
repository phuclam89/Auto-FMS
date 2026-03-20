package JobOrder.Rate;

import Base.BaseTest;
import JobOrder.Element.ElementRate;
import JobOrder.Element.ElementRateBtn;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RateController extends JobOrderRate {
    ElementRate elementRate = new ElementRate(driver);
    ElementRateBtn elementRateBtn = new ElementRateBtn(driver);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public void addRowSellingShipment(String wiptype) throws InterruptedException {
        elementRateBtn.getBtn_add_rate().click();
        Thread.sleep(500);
        int location = elementRate.getQuantityofListSellingRate(); // luôn add vào dòng cuối cùng
        elementRate.getSellingChargecode(location).click();
        Thread.sleep(500);
        elementRate.getSellingChargecode(location).sendKeys("VGM");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'VGM')]"))).click();
        elementRate.getSellingUnit(location).click();
        Thread.sleep(500);
        elementRate.getSellingUnit(location).sendKeys("shipment");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'SHIPMENT')]"))).click();
        elementRate.getSellingUnitPrice(location).click();
        elementRate.getSellingUnitPrice(location).sendKeys("1100");
        elementRate.getSellingQuantity(location).click();
        elementRate.getSellingQuantity(location).sendKeys("1");
        elementRate.getSellingWipSource(location).click();
        elementRate.getSellingWipSource(location).click();
        if(wiptype.equals("shipment")){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'SHIPMENT')]"))).click();
        }
        else if (wiptype.equals("customs")){
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'CUSTOMS')]"))).click();
        }
        else if(wiptype.equals("transport")) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'TRANSPORT')]"))).click();
        }
        elementRateBtn.getBtn_Selling_save().click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'toast')]")));
    }

    public void deleteRowsellingWip(){
        wait.until(ExpectedConditions.elementToBeClickable(elementRateBtn.getBtn_Selling_deleteRate(0)));
        elementRateBtn.getBtn_Selling_deleteRate(0).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'Are you sure you want to delete this record?']")));
        elementRateBtn.getBtn_delete_Ok().click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'successfully')]")));
    }

}
