package JobOrder.Detail;

import Base.BaseTest;
import Enum.RoleType;
import JobOrder.Element.ElementJO;
import JobOrder.Element.ElementJOBtn;
import JobOrder.Rate.RateController;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import Enum.Type;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class JOController extends JobOrderDetails {
    RoleType Roletype;
    ElementJO ElementJO = new ElementJO(driver);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    ElementJOBtn elementJOBtn = new ElementJOBtn(driver);
    RateController rateController = new RateController();
    public String getJobno(){
        return jobno;
    }

    public static String ChoosePICDocumentStaff(String type) {
        String staff;
        if (type.equals("IMPORT")) {
            return "Import-autotest"; //name của staff import
        }
        if (type.equals("EXPORT")) {
            return "export-autotest";
        }
        return null;
    }

    public static String ChoosePICLogStaff() {
        return "log-autotest";
    }

    public static String JOStatus() {
        List<WebElement> elements;
        List<String> statuslist = new ArrayList<>(Arrays.asList("Draft", "Pending", "Active","Declined"));
        for (String status : statuslist) {
            elements = driver.findElements(By.xpath("//span[text() = '" + status + "']"));
            if (elements.size() > 0) {
                return status;
            }
        }
        return "";
    }
    public boolean CheckEnable(WebElement Element) {
        return Element.isEnabled();
    }
    public  void newJO() throws InterruptedException {
        WebElement btn_plus = driver.findElement(By.xpath("//button[@type = 'button' and contains(@aria-label,'Shift + Enter')]"));
        btn_plus.click();
        Thread.sleep(500);
        Assert.assertEquals((driver.findElement(By.xpath("//span[text() = 'New']"))).getText(), "New");
    }
    public void createRate(String Jobno) throws InterruptedException {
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
    public void createRate_haveShipmentandCustoms(String Jobno) throws InterruptedException {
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
            Thread.sleep(1000);
            rateController.createCostingRate_shipment();
            Thread.sleep(1000);
            rateController.createSellingRate_customs();
            Thread.sleep(1000);
            rateController.createCostingRate_customs();
            Thread.sleep(1000);
        }
    }
    public void createJobOrder(String ContMode, String Type, Boolean shipment, Boolean service) throws InterruptedException { //( Contmode ,Import/Export/, Có shipment thì truyền 1, Có service thì truyền 1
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
        ElementJO.getHblNo().sendKeys(getHblNo());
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
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", ElementJO.getCheckbox_Destination_Customs());
            Thread.sleep(500);
            if(Type.equals("IMPORT")){
                wait.until(ExpectedConditions.elementToBeClickable(ElementJO.getCheckbox_Destination_Customs()));
                ElementJO.getCheckbox_Destination_Customs().click();
            }else {
                wait.until(ExpectedConditions.elementToBeClickable(ElementJO.getCheckbox_Origin_Customs()));
                ElementJO.getCheckbox_Origin_Customs().click();
            }
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", ElementJO.getPICLogsDepartment());
            Thread.sleep(500);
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
            Thread.sleep(1000);
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", elementJOBtn.getBtn_deletedepartmentPICLogistic());
            elementJOBtn.getBtn_deletedepartmentPICLogistic().click();
        }
        elementJOBtn.getBtn_save().click();
        status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()= 'Draft']")));
        jobno = driver.findElement(By.xpath("//span[contains(text(), 'JO')]")).getText();
        Thread.sleep(1000);
    }

    public void sendJO(){
        wait.until(ExpectedConditions.elementToBeClickable(elementJOBtn.btn_sendJO()));
        elementJOBtn.btn_sendJO().click();
        wait.until(ExpectedConditions.elementToBeClickable(elementJOBtn.btn_Save_inPopupSendJO()));
        elementJOBtn.btn_Save_inPopupSendJO().click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'successfully')]")));
    }
    public void deleteJO(String JobNo) throws InterruptedException {//Delete khi đã ở trong 1 JO details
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




}
