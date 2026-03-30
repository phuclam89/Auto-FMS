package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import Enum.PersonInCharge;

public class ElementJO {
    ChromeDriver driver;


    public ElementJO(ChromeDriver driver) {
        this.driver = driver;
    }

    public WebElement getType() {
        return driver.findElement(By.xpath("//input[@name = 'type']//preceding-sibling::div"));
    }

    public WebElement getDepartment_PICTransport() {
        return driver.findElement(By.xpath("//input[@id = 'picTransport.department']"));
    }

    public WebElement getJobList() {
        return driver.findElement(By.xpath("//div[text()='Job Order']/parent::a/parent::li"));
    }

    public WebElement getCheckbox_Destination_inland_transport() {
        return driver.findElement(By.xpath("//div[@name = 'desIsTransport']"));
    }
    public WebElement getCheckbox_Destination_Customs() {
        return driver.findElement(By.xpath("//div[@name = 'desIsCustoms']"));
    }
    public WebElement getCheckbox_Origin_Customs() {
        return driver.findElement(By.xpath("//div[@name = 'originIsCustoms']"));
    }

    public WebElement getCheckbox_Origin_inland_transport() {
        return driver.findElement(By.xpath("//div[@name = 'originIsTransport']"));
    }

    public WebElement getFreightMode() {
        return driver.findElement(By.xpath("//div[@id='freightMode']"));
    }

    public WebElement getCont_Mode() {
        return driver.findElement(By.xpath("//div[@id='contMode']"));
    }


    public WebElement getPol() {
        return driver.findElement(By.xpath("//input[@id='pol']"));
    }

    public WebElement getPod() {
        return driver.findElement(By.xpath("//input[@id='pod']"));
    }

    public WebElement getEtd() {
        return driver.findElement(By.xpath("//input[@id='polEtd']"));
    }

    public WebElement getEta() {
        return driver.findElement(By.xpath("//input[@id='podEta']"));
    }

    public WebElement getHblNo() {
        return driver.findElement(By.xpath("//input[@id ='hblNo']"));
    }

    public WebElement getARName() {
        return driver.findElement(By.xpath("//label[@id ='accountReceivable-label' and text() = 'Name']//following-sibling::div//child::input[@id ='accountReceivable']"));
    }

    public WebElement getARCode() {
        return driver.findElement(By.xpath("//label[@id ='accountReceivable-label' and text() = 'Code']//following-sibling::div//child::input[@id ='accountReceivable']"));
    }

    public WebElement getBookingClient() {
        return driver.findElement(By.xpath("//input[@id ='bookingClient']"));
    }

    public WebElement getConsigneeCode() {
        return driver.findElement(By.xpath("//label[@id ='consignee-label' and text() = 'Code']//following-sibling::div//child::input[@id ='consignee']"));
    }

    public WebElement getConsigneeName() {
        return driver.findElement(By.xpath("//label[@id ='consignee-label' and text() = 'Name']//following-sibling::div//child::input[@id ='consignee']"));
    }

    public WebElement getPICDocsName() {
        return driver.findElement(By.xpath("//label[@id ='personInCharges.5.staff-label' and text() = 'Name']//following-sibling::div//child::input[@id ='personInCharges.5.staff']"));
    }

    public WebElement getPICLogsDepartment() {
        return driver.findElement(By.xpath("//label[@id ='personInCharges.4.department-label' and text() = 'Department']//following-sibling::div//child::input[@id ='personInCharges.4.department']"));
    }

    public WebElement getPICLogsName() {
        return driver.findElement(By.xpath("//label[@id ='personInCharges.4.staff-label' and text() = 'Name']//following-sibling::div//child::input[@id ='personInCharges.4.staff']"));
    }

    public WebElement getPICDocsDepartment() {
        return driver.findElement(By.xpath("//label[@id ='personInCharges.5.department-label' and text() = 'Department']//following-sibling::div//child::input[@id ='personInCharges.5.department']"));
    }

    public WebElement getShipmentType() {
        return driver.findElement(By.xpath("//input[@id ='shipmentType']"));
    }

    public WebElement getStatusDraft() {
        return driver.findElement(By.xpath("//span[text() = 'Draft']"));
    }

    public WebElement getStatusActive() {
        return driver.findElement(By.xpath("//span[text() = 'Active']"));
    }

    public WebElement getStatusPending() {
        return driver.findElement(By.xpath("//span[text() = 'Pending']"));
    }

    public WebElement getRatetab() {
        return driver.findElement(By.xpath("//span[text()= 'Rate']"));
    }

    public List<WebElement> getListJO() {
        return driver.findElements(By.xpath("//span[@style= 'font-family: Roboto; font-size: 16px; font-weight: 500; color: rgb(0, 0, 0); user-select: text;' and text()='Sales']"));
    }

    public List<WebElement> getDetailJO() {
        return driver.findElements(By.xpath("//span[@style= 'font-family: Roboto; font-size: 16px; font-weight: 500; color: rgb(0, 0, 0); user-select: text;' and text()='Sales']"));
    }

    public WebElement statusPICservice(){
        return driver.findElement(By.xpath("//span[text() = '"+PersonInCharge.PIC_SERVICE.getDisplay()+"']/parent::div//following-sibling::div/span"));
    }
    public WebElement statusPICdoc(){
        return driver.findElement(By.xpath("//span[text() = '"+PersonInCharge.PIC_DOCUMENT.getDisplay()+"']/parent::div//following-sibling::div/span"));
    }


}

