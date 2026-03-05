package JobOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementJOBtn {
    //Button,...
    public WebElement getBtn_save() {
        return btn_save;
    }

    private WebElement btn_save;

    public WebElement getBtn_deletedepartmentPICDocument() {
        return btn_deletedepartmentPICDocument;
    }

    public WebElement getBtn_deletedepartmentPICLogistic() {
        return btn_deletedepartmentPICLogistic;
    }

    private WebElement btn_deletedepartmentPICLogistic;
    private WebElement btn_deletedepartmentPICDocument;


    public WebElement getBtn_delete() {
        return btn_delete;
    }

    private WebElement btn_delete;
    public ElementJOBtn(ChromeDriver driver){
        btn_save = driver.findElement(By.xpath("//span[text() = 'Save']/parent::button"));
        btn_deletedepartmentPICDocument = driver.findElement(By.xpath("//label[@id ='personInCharges.5.department-label' and text() = 'Department']//following-sibling::div//button[.//*[local-name()='svg' and @data-testid='CloseIcon']]"));
        btn_deletedepartmentPICLogistic = driver.findElement(By.xpath("//label[@id ='personInCharges.4.department-label' and text() = 'Department']//following-sibling::div//*[local-name()='svg' and @data-testid='CloseIcon']"));
    }

}
