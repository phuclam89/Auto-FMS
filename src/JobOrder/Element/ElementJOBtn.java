package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.WebDriverListener;

public class ElementJOBtn {
    //Button,...
    ChromeDriver driver;

    public ElementJOBtn(ChromeDriver driver) {
        this.driver = driver;
    }

    public WebElement getBtn_save() {
        return driver.findElement(By.xpath("//span[text() = 'Save']/parent::button"));
    }

    public WebElement getBtn_deletedepartmentPICDocument() {
        return driver.findElement(By.xpath("//label[@id ='personInCharges.5.department-label' and text() = 'Department']//following-sibling::div//button[.//*[local-name()='svg' and @data-testid='CloseIcon']]"));
    }

    public WebElement getBtn_deletedepartmentPICLogistic() {
        return driver.findElement(By.xpath("//label[@id ='personInCharges.4.department-label' and text() = 'Department']//following-sibling::div//*[local-name()='svg' and @data-testid='CloseIcon']"));
    }

    public WebElement btn_action(){
        return driver.findElement(By.xpath("//span[text() = 'Actions']//parent::button"));
    }
    public WebElement btn_Unsend(){
        return driver.findElement(By.xpath("//span[text() = 'Unsend']/parent::div/parent::div"));
    }
    public WebElement btn_ok(){
        return driver.findElement(By.xpath("//button[@style = 'box-shadow: none; background-color: transparent; flex: 1 1 0%; margin-left: 0px; margin-right: 8px; padding-left: 16px; padding-right: 16px; border-radius: 4px; opacity: 1; align-self: center; height: 34px; min-width: 34px; border-color: rgb(244, 67, 54); border-width: 1px; border-style: solid;']"));
    }
    public WebElement btn_sendJO(){
        return driver.findElement(By.xpath("//span[text()='Send Job Order']/parent::button"));
    }
    public WebElement btn_Save_inPopupSendJO(){
        return driver.findElement(By.xpath("//p[text()='Send this Job Order to the following Person(s) In Charge?']/parent::div//child::button"));
    }




}
