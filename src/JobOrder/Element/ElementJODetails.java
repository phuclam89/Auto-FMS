package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementJODetails
{
    ChromeDriver driver;
    public ElementJODetails(ChromeDriver driver){
        this.driver = driver;
    }
    public WebElement getStatusDraft() {
        return driver.findElement(By.xpath("//span[text() = 'Draft']"));
    }

    public WebElement getStatusActive() {
        return  driver.findElement(By.xpath("//span[text() = 'Active']"));
    }

    public WebElement getStatusPending() {
        return driver.findElement(By.xpath("//span[text() = 'Pending']"));
    }





}
