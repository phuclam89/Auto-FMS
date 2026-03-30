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
    JavascriptExecutor js = (JavascriptExecutor) driver;

    public void addRowSellingRate(String wiptype) throws InterruptedException {
        elementRateBtn.getBtn_Selling_add_rate().click();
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

    public void addRowCostingRate(String wiptype) throws InterruptedException {
        elementRateBtn.getBtn_Costing_add_rate().click();
        Thread.sleep(500);
        int location = elementRate.getQuantityofListCostingRate(); // luôn add vào dòng cuối cùng
        elementRate.getCostingChargecode(location).click();
        Thread.sleep(500);
        elementRate.getCostingChargecode(location).sendKeys("VGM");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'VGM')]"))).click();
        elementRate.getAPcode(location).click();
        Thread.sleep(500);
        elementRate.getAPcode(location).sendKeys("CS002106");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'CS002106')]"))).click();
        elementRate.getCostingUnit(location).click();
        Thread.sleep(500);
        elementRate.getCostingUnit(location).sendKeys("shipment");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'SHIPMENT')]"))).click();
        elementRate.getCostingUnitPrice(location).click();
        elementRate.getCostingUnitPrice(location).sendKeys("1100");
        elementRate.getCostingQuantity(location).click();
        elementRate.getCostingQuantity(location).sendKeys("1");
        elementRate.getCostingWipSource(location).click();
        elementRate.getCostingWipSource(location).click();
        if(wiptype.equals("shipment")){
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'SHIPMENT')]"))).click();
        }
        else if (wiptype.equals("customs")){
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'CUSTOMS')]"))).click();
        }
        else if(wiptype.equals("transport")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'TRANSPORT')]"))).click();
        }
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", elementRateBtn.getBtn_Costing_save());
        Thread.sleep(500);
        elementRateBtn.getBtn_Costing_save().click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'toast')]")));
    }
    public void deleteRowcostingWip(){
        wait.until(ExpectedConditions.elementToBeClickable(elementRateBtn.getBtn_Costing_deleteRate(0)));
        elementRateBtn.getBtn_Costing_deleteRate(0).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'Are you sure you want to delete this record?']")));
        elementRateBtn.getBtn_delete_Ok().click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'successfully')]")));
    }


    public void createCostingRate_shipment() throws InterruptedException {
        addRowCostingRate("shipment");
    }
    public void createSellingRate_shipment() throws InterruptedException {
        addRowSellingRate("shipment");
    }
    public void createSellingRate_customs() throws InterruptedException {
        addRowSellingRate("customs");
    }
    public void createCostingRate_customs() throws InterruptedException {
        addRowCostingRate("customs");
    }
    public void createSellingRate_transport() throws InterruptedException {
        addRowSellingRate("transport");
    }

}
