package JobOrder.Detail;

import Base.BaseTest;
import Base.DataUtils;
import JobOrder.Element.ElementJO;
import JobOrder.Element.ElementJOBtn;
import JobOrder.Element.ElementJODetails;
import JobOrder.JobOrderList;
import JobOrder.Rate.RateController;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class JobOrderDetails extends BaseTest {
    JavascriptExecutor js;
    JobOrderList ListJO = new JobOrderList();
    ElementJO ElementJO;
    ElementJOBtn elementJOBtn;
    WebDriverWait wait;

    String hblNo = DataUtils.randomText(10);
    String jobno;
    WebElement status;
    ElementJODetails ElementJODetails;
    RateController rateController;
    JOController joController;
    JOControllerPending joControllerPending;


    @BeforeClass()
    public void Setup() throws InterruptedException {
        ListJO.GoJobOrderlist();
        Thread.sleep(500);
    }

    @BeforeMethod
    public void DetailsJobOrder() throws InterruptedException {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        ElementJO = new ElementJO(driver);
        elementJOBtn = new ElementJOBtn(driver);
        rateController = new RateController();
        joControllerPending = new JOControllerPending();
        joController = new JOController();
    }

    @AfterMethod
    public void BackList() throws InterruptedException {
        ElementJO.getJobList().click();
    }

    @Test(enabled = false)
    public void AllFieldRequired() throws InterruptedException {
        joController.newJO();
        Thread.sleep(1000);
        elementJOBtn.getBtn_save().click();
        List<WebElement> Elements = driver.findElements(By.xpath("//span[text() = '*' and @aria-hidden = 'true']"));
        List<WebElement> errorBlank = driver.findElements(By.xpath("//p[text() = 'This field cannot be blank' ]"));
        Assert.assertEquals(Elements.size(), errorBlank.size());
    }

    @Test(enabled = false)
    public void CheckRequiredPolPOD() throws InterruptedException {
        joController.newJO();
        if (ElementJO.getType().getText().equals("IMPORT")) {
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='pol-label']/span")).size(), 0, "POL bị required khi type là Import"); // dấu * không tồn tại thì mảng này = 0;
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='pod-label']/span")).size(), 0, "POD không required khi type là Import");
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='polEtd-label']/span")).size(), 0, "ETD bị required khi type là Import");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='podEta-label']/span")).size(), 0, "ETA không required khi type là Import");
            ElementJO.getType().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'EXPORT']"))).click();
            Thread.sleep(500);
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='pod-label']/span")).size(), 0, "POD bị required khi type là Export");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='pol-label']/span")).size(), 0, "POL không required khi type là Export");
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='podEta-label']/span")).size(), 0, "ETA bị required khi type là Import");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='polEtd-label']/span")).size(), 0, "ETD không required khi type là Import");
        } else {
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='pod-label']/span")).size(), 0, "POD bị required khi type là Export");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='pol-label']/span")).size(), 0, "POL không required khi type là Export");
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='podEta-label']/span")).size(), 0, "ETA bị required khi type là Import");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='polEtd-label']/span")).size(), 0, "ETD không required khi type là Import");
            ElementJO.getType().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'IMPORT']"))).click();
            Thread.sleep(500);
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='pol-label']/span")).size(), 0, "POL bị required khi type là Import");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='pod-label']/span")).size(), 0, "POD không required khi type là Import");
            Assert.assertEquals(driver.findElements(By.xpath("//label[@id='polEtd-label']/span")).size(), 0, "ETD bị required khi type là Import");
            Assert.assertNotEquals(driver.findElements(By.xpath("//label[@id='podEta-label']/span")).size(), 0, "ETA không required khi type là Import");
        }
    }

    @Test(enabled = false)
    public void DisableFieldModeAir() throws InterruptedException {
        joController.newJO();
        if (!ElementJO.getFreightMode().getText().equals("AIR")) {
            ElementJO.getFreightMode().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'AIR']"))).click();
        }
        Assert.assertEquals(driver.findElements(By.xpath("//label[@id='contMode-label']/following-sibling::div")).size(), 0, "Cont Mode vẫn hiển thị khi Mode là AIR");
    }


    @Test(enabled = false)//checkdisable PIC-Transport khi không chọn inland transport
    public void CheckDisablepicTransportNew() throws InterruptedException {
        joController.newJO();
        //Case Import
        Assert.assertEquals(ElementJO.getType().getText(), "IMPORT");
//        Assert.assertEquals(ElementJO.getCheckbox_Destination_inland_transport().getAttribute("value"),"false");
        Assert.assertFalse(CheckEnable(ElementJO.getDepartment_PICTransport()), "PIC Transport Enable");
        //Case Export
        System.out.println(ElementJO.getType().getText());
        if (ElementJO.getType().getText().equals("IMPORT")) {
            ElementJO.getType().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'EXPORT']"))).click();
            Thread.sleep(500);
        }
        Assert.assertFalse(CheckEnable(ElementJO.getDepartment_PICTransport()), "PIC Transport Enable");
    }

    @Test(enabled = false) //CheckEnable PIC-Transport khi chọn inland transport
    public void CheckEnablepicTransportNew() throws InterruptedException {
        joController.newJO();
        // Import -----------------------------------
        if (ElementJO.getType().getText().equals("EXPORT")) {
            ElementJO.getType().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'IMPORT']"))).click();
            Thread.sleep(500);
        }
        if (ElementJO.getCheckbox_Destination_inland_transport().getAttribute("value").equals("false")) {
            Assert.assertFalse(CheckEnable(ElementJO.getDepartment_PICTransport()), "PIC Transport Enable Case IMPORT");
            ElementJO.getCheckbox_Destination_inland_transport().click();
            Thread.sleep(500);
        }
        Assert.assertTrue(CheckEnable(ElementJO.getDepartment_PICTransport()), "PIC Transport Disable Case IMPORT");
        // Export -----------------------------------
        if (ElementJO.getType().getText().equals("IMPORT")) {
            ElementJO.getType().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'EXPORT']"))).click();
            Thread.sleep(500);
        }
        if (ElementJO.getCheckbox_Origin_inland_transport().getAttribute("value").equals("false")) {
            Assert.assertFalse(CheckEnable(ElementJO.getDepartment_PICTransport()), "PIC Transport Enable Case EXPORT");
            ElementJO.getCheckbox_Origin_inland_transport().click();
            Thread.sleep(500);
        }
        Assert.assertTrue(CheckEnable(ElementJO.getDepartment_PICTransport()), "PIC Transport Disable Case EXPORT");
    }

    //Có service thì phải check vào destination làm sau
//    @Test
//    public void JobOrderBoth() throws InterruptedException{
//        CreateJobOrder("FCL","IMPORT",true,true);
//    }
    @Test()
    public void JobOrderOnlyShipment() throws InterruptedException {
        joController.newJO();
        joController.createJobOrder("FCL", "IMPORT", true, false);
        jobno = driver.findElement(By.xpath("//span[contains(text(), 'JO')]")).getText();
        joController.createRate(joController.getJobno());
        joController.sendJO();

    }
    @Test
    public void unSend() throws InterruptedException {
        List<WebElement> Elements;
        Elements = ElementJO.getListJO();
        System.out.println("abc" + jobno);
        if (Elements.size() != 0) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), '" + jobno + "')]"))).click();
            Thread.sleep(2000);
        }
        joControllerPending.unsendJO();
    }
//    @Test //Có service thì phải check vào destination làm sau
//    public void JobOrderOnlyService() throws InterruptedException{
//        CreateJobOrder("FCL","IMPORT",false,true);
//    }
    // Trả về false nếu field bị disable

    public boolean CheckEnable(WebElement Element) {
        return Element.isEnabled();
    }

    public boolean CheckNull(String string) {
        if (string == "") {  //getText không trả null mà trả "" nếu không có giá trị
            return true;
        }
        return false;
    }

    public void DeleteJO(String JobNo) throws InterruptedException {//Delete khi đã ở trong 1 JO details
        List<WebElement> Elements;
        //Kiêm tra xem có đang ở list không -> nếu ở list thì vào details
        Elements = driver.findElements(By.xpath("//span[@style= 'font-family: Roboto; font-size: 16px; font-weight: 500; color: rgb(0, 0, 0); user-select: text;' and text()='Sales']"));
        if (Elements.size() != 0) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), '" + JobNo + "')]"))).click();
            Thread.sleep(2000);
        }
        Elements = driver.findElements(By.xpath("//span[contains(text(), 'JO')]"));
        if (Elements.size() > 0) {
            WebElement btn_action = driver.findElement(By.xpath("//span[contains(text(), 'Actions')]//parent::button"));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", btn_action);
            Thread.sleep(1000);//Đợi layout ổn định
            btn_action.click();
            WebElement btn_cancel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Cancel')]//parent::div")));
            btn_cancel.click();
            Thread.sleep(500);
            List<WebElement> warnings = driver.findElements(By.xpath("//p[contains(text(),'confirm')]"));
            Assert.assertNotEquals(warnings.size(), 0, "Không hiển thị warning khi delete JO");
            WebElement btn_ok = driver.findElement(By.xpath("//span[contains(text(),'OK')]//parent::button"));
            btn_ok.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='alert' and contains(.,'Cancel')]")));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@role='alert' and contains(.,'Cancel')]")));
            status = driver.findElement(By.xpath("//span[text()= 'Cancel']"));
            Assert.assertEquals(status.getText(), "CANCEL");
        }
    }

    public String getHblNo() {
        return hblNo;
    }


}
