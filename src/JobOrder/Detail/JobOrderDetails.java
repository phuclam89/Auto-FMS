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
    String hblNo;
    String Jobno;
    WebElement status;
    ElementJODetails ElementJODetails;
    RateController rateController;
    public String getJobno(){
        return Jobno;
    }

    @BeforeClass()
    public void Setup() throws InterruptedException {
        ListJO.GoJobOrderlist();
        Thread.sleep(500);
        hblNo = DataUtils.randomText(10);

    }

    @BeforeMethod
    public void DetailsJobOrder() throws InterruptedException {
        WebElement btn_plus = driver.findElement(By.xpath("//button[@type = 'button' and contains(@aria-label,'Shift + Enter')]"));
        btn_plus.click();
        Thread.sleep(500);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        Assert.assertEquals(wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//span[text() = 'New']"))), "New");
//        }
        Assert.assertEquals((driver.findElement(By.xpath("//span[text() = 'New']"))).getText(), "New");
        Thread.sleep(1000);
        ElementJO = new ElementJO(driver);
        elementJOBtn = new ElementJOBtn(driver);
        rateController = new RateController();
    }

    @AfterMethod
    public void BackList() throws InterruptedException {
        ElementJO.getJobList().click();
    }

    @Test
    public void AllFieldRequired() throws InterruptedException {
        Thread.sleep(1000);
        elementJOBtn.getBtn_save().click();
        List<WebElement> Elements = driver.findElements(By.xpath("//span[text() = '*' and @aria-hidden = 'true']"));
        List<WebElement> errorBlank = driver.findElements(By.xpath("//p[text() = 'This field cannot be blank' ]"));
        Assert.assertEquals(Elements.size(), errorBlank.size());
    }

    @Test
    public void CheckRequiredPolPOD() throws InterruptedException {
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

    @Test
    public void DisableFieldModeAir() {
        if (!ElementJO.getFreightMode().getText().equals("AIR")) {
            ElementJO.getFreightMode().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'AIR']"))).click();
        }
        Assert.assertEquals(driver.findElements(By.xpath("//label[@id='contMode-label']/following-sibling::div")).size(), 0, "Cont Mode vẫn hiển thị khi Mode là AIR");
    }


    @Test //checkdisable PIC-Transport khi không chọn inland transport
    public void CheckDisablepicTransportNew() throws InterruptedException {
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

    @Test //CheckEnable PIC-Transport khi chọn inland transport
    public void CheckEnablepicTransportNew() throws InterruptedException {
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
    @Test
    public void JobOrderOnlyShipment() throws InterruptedException {
        CreateJobOrder("FCL", "IMPORT", true, false);
        sendJO(getJobno());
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

    public void CreateJobOrder(String ContMode, String Type, Boolean shipment, Boolean service) throws InterruptedException { //( Contmode ,Import/Export/, Có shipment thì truyền 1, Có service thì truyền 1
        Assert.assertEquals(ElementJO.getFreightMode().getText(), "OCEAN", "Mặc định MODE không phải OCEAN");
        Assert.assertEquals(ElementJO.getType().getText(), "IMPORT", "Mặc định TYPE không phải IMPORT");
        Assert.assertTrue(CheckNull(ElementJO.getCont_Mode().getText()), "Mặc định Cont Mode không null");
        if (ContMode.equals("FCL")) {
            ElementJO.getCont_Mode().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'FCL']"))).click();
        }
        if (ContMode.equals("LCL")) {
            ElementJO.getCont_Mode().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = 'LCL']"))).click();
        }
        if (!Type.equals(ElementJO.getType().getText())) {
            ElementJO.getType().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[text() = '" + Type + "']"))).click();

        }
        ElementJO.getShipmentType().click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'FREEHAND')]"))).click();
        ElementJO.getPol().sendKeys("VNSGN");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'VNSGN')]"))).click();
        ElementJO.getPod().sendKeys("VNHAN");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'VNHAN')]"))).click();
        ElementJO.getEtd().sendKeys("01/01/2026");
        ElementJO.getEta().sendKeys("01/12/2026");
        ElementJO.getHblNo().sendKeys(hblNo);
        ElementJO.getBookingClient().sendKeys("AUTOTEST");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'CS002106 - AUTOTEST')]"))).click();
        ElementJO.getConsigneeCode().sendKeys("CS002107");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'CS002107')]"))).click();
        ElementJO.getARCode().sendKeys("CS002108");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'CS002108')]"))).click();
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", elementJOBtn.getBtn_deletedepartmentPICDocument());
        Thread.sleep(500);//Đợi layout ổn định
        //Xử lý PIC Document
        if (shipment) {
            if (ElementJO.getPICDocsDepartment().getAttribute("value").equals("")) { //check rỗng
                ElementJO.getPICDocsDepartment().sendKeys(Type);
                WebElement PICDocDepartment = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'" + Type + "')]")));
                PICDocDepartment.click();
            } else {
                Assert.assertEquals(ElementJO.getPICDocsDepartment().getAttribute("value"), Type, "Type của PIC Document không cùng loại với Type");
            }
            ElementJO.getPICDocsName().sendKeys(JOController.ChoosePICDocumentStaff(Type));
            WebElement PICDocStaff = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'" + JOController.ChoosePICDocumentStaff(Type) + "')]")));
            Thread.sleep(500);
            PICDocStaff.click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(elementJOBtn.getBtn_deletedepartmentPICDocument())).click();
        }
        if (service) {
            //Xử lý PIC Logs
            if (ElementJO.getPICLogsDepartment().getAttribute("value").equals("")) { //check rỗng
                ElementJO.getPICLogsDepartment().sendKeys("Logistics");
                WebElement PICLogDepartment = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'Logistics')]")));
                PICLogDepartment.click();
            }
            ElementJO.getPICLogsName().sendKeys(JOController.ChoosePICLogStaff());
            WebElement PICLogStaff = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'" + JOController.ChoosePICLogStaff() + "')]")));
            Thread.sleep(500);
            PICLogStaff.click();
        } else {
            elementJOBtn.getBtn_deletedepartmentPICLogistic().click();
        }
        elementJOBtn.getBtn_save().click();
//        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.xpath("//span[text() = 'New']"),"New")));
        status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()= 'Draft']")));
        Jobno = driver.findElement(By.xpath("//span[contains(text(), 'JO')]")).getText();
        Thread.sleep(1000);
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

    public void sendJO(String Jobno) throws InterruptedException {
        List<WebElement> Elements;
        Elements = driver.findElements(By.xpath("//span[@style= 'font-family: Roboto; font-size: 16px; font-weight: 500; color: rgb(0, 0, 0); user-select: text;' and text()='Sales']"));
        if (Elements.size() != 0) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), '" + Jobno + "')]"))).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id = 'code' and @value ='" + Jobno + "']")));
        if (JOController.JOStatus().equals("Draft")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()= 'Rate']")));
            ElementJO.getRatetab().click();
            Thread.sleep(1000);
            rateController.createSellingRate_shipment();
            Thread.sleep(2000);
            rateController.createCostingRate_shipment();
            Thread.sleep(2000);
        }
    }


}
