package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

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

    public WebElement getBtn_delete() {
        return null;
    }

    public WebElement getBtn_add_rate(){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/ancestor::div[@style ='padding: 0px;']//following-sibling::div//descendant::button[@aria-label='Shift + Enter']"));
    }

}
