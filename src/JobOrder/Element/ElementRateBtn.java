package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementRateBtn {
    ChromeDriver driver;
    public ElementRateBtn(ChromeDriver driver){
        this.driver = driver;
    }
    public WebElement getBtn_add_rate(){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/ancestor::div[@style ='padding: 0px;']//following-sibling::div//descendant::button[@aria-label='Shift + Enter']"));
    }
}
