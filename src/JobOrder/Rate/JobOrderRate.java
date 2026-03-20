package JobOrder.Rate;

import Base.BaseTest;
import JobOrder.Detail.JOController;
import JobOrder.Detail.JobOrderDetails;
import JobOrder.Element.ElementJO;
import JobOrder.Element.ElementJOBtn;
import JobOrder.Element.ElementRate;
import JobOrder.Element.ElementRateBtn;
import JobOrder.JobOrderList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class JobOrderRate extends BaseTest {
    ElementJO elementJO;
    ElementJOBtn elementJOBtn;
    JobOrderList ListJO = new JobOrderList();
    WebDriverWait wait;
    JobOrderDetails details;
    ElementRateBtn elementRateBtn;
    ElementRate elementRate;
    RateController rateController;


    @BeforeClass()
    public void Setup() throws InterruptedException {
        ListJO.GoJobOrderlist();
        Thread.sleep(2000);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        elementJO = new ElementJO(driver);
        elementJOBtn = new ElementJOBtn(driver);
        elementRate = new ElementRate(driver);
        elementRateBtn = new ElementRateBtn(driver);
        rateController = new RateController();
    }

    @BeforeMethod
    public void tabRate() throws InterruptedException {
        String jobno = "JO26030019";
        List<WebElement> Elements;
        Elements = elementJO.getListJO();
        if (Elements.size() != 0) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), '" + jobno + "')]"))).click();
            Thread.sleep(2000);
        }
        Elements = elementJO.getDetailJO();
        if (Elements.size() != 0) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), '" + jobno + "')]"))).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id = 'code' and @value ='" + jobno + "']")));
        if (JOController.JOStatus().equals("Draft")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()= 'Rate']")));
            elementJO.getRatetab().click();
            Thread.sleep(2000);
        }
    }

    @Test
    public void createSellingRate() throws InterruptedException {
        rateController.addRowSellingRate("shipment");
        Thread.sleep(2000);
        rateController.addRowSellingRate("customs");
        Thread.sleep(2000);
        rateController.addRowSellingRate("transport");
    }

    @Test
    public void createCostingRate() throws InterruptedException {
        rateController.addRowCostingRate("Shipment");
    }

    @Test
    public void deleteSellingRate(){
        rateController.deleteRowsellingWip();
    }

    @Test
    public void deleteCostingRate(){
        rateController.deleteRowcostingWip();
    }



}
