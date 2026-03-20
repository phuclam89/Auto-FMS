package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementRateBtn {
    ChromeDriver driver;
    public ElementRateBtn(ChromeDriver driver){
        this.driver = driver;
    }
    public WebElement getBtn_Selling_add_rate(){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/ancestor::div[@style ='padding: 0px;']//following-sibling::div//descendant::button[@aria-label='Shift + Enter']"));
    }
    public WebElement getBtn_Selling_save(){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::span[text()='Save']//parent::button"));
    }
    public WebElement getBtn_Selling_deleteRate(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//descendant::button[@titletooltip='Delete']"));
    }
    public WebElement getBtn_delete_Ok(){
        return driver.findElement(By.xpath("//button[@style = 'box-shadow: none; background-color: transparent; flex: 1 1 0%; margin-left: 0px; margin-right: 8px; padding-left: 16px; padding-right: 16px; border-radius: 4px; opacity: 1; align-self: center; height: 34px; min-width: 34px; border-color: rgb(244, 67, 54); border-width: 1px; border-style: solid;']"));
    }
    public WebElement getBtn_Costing_add_rate(){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/ancestor::div[@style ='padding: 0px;']//following-sibling::div//descendant::button[@aria-label='Shift + Enter']"));
    }
    public WebElement getBtn_Costing_save(){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::span[text()='Save']//parent::button"));
    }
    public WebElement getBtn_Costing_deleteRate(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//descendant::button[@titletooltip='Delete']"));
    }
}
