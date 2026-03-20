package JobOrder.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementRate {
    ChromeDriver driver;
    public ElementRate(ChromeDriver driver){
        this.driver = driver;
    }
    public int getQuantityofListSellingRate(){
        WebElement elementquantity = driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::span[@data-ref ='lbLastRowOnPage']"));
        String quantity = elementquantity.getText();
        String numberOnly = quantity.replaceAll("[^0-9]", "");
        return Integer.parseInt(numberOnly) - 1;
    }
    public int getQuantityofListCostingRate(){
        WebElement elementquantity = driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::span[@data-ref ='lbLastRowOnPage']"));
        String quantity = elementquantity.getText();
        String numberOnly = quantity.replaceAll("[^0-9]", "");
        return Integer.parseInt(numberOnly) - 1;
    }
    public WebElement getSellingChargecode(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='chargeCode']"));
    }
    public WebElement getSellingCurrency(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='currency']"));
    }
    public WebElement getSellingUnit(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='chargeCodeUnit']"));
    }
    public WebElement getSellingUnitPrice(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='unitPrice']"));
    }
    public WebElement InputSellingUnitPrice(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='unitPrice']//span"));
    }
    public WebElement getSellingQuantity(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='quantity']"));
    }
    public WebElement InputSellingQuantity(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='quantity']//span"));
    }
    public WebElement getSellingSubtotal(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='estSubTotal']"));
    }
    public WebElement getSellingWipSource(int location){
        return driver.findElement(By.xpath("//span[text() = 'Selling Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='wipSourceType']"));
    }

    public WebElement getCostingChargecode(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='chargeCode']"));
    }
    public WebElement getAPcode(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='apClientCode']"));
    }
    public WebElement getCostingCurrency(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='currency']"));
    }
    public WebElement getCostingUnit(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='chargeCodeUnit']"));
    }
    public WebElement getCostingUnitPrice(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='unitPrice']"));
    }
    public WebElement InputCostingUnitPrice(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='unitPrice']//span"));
    }
    public WebElement getCostingQuantity(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='quantity']"));
    }
    public WebElement InputCostingQuantity(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='quantity']//span"));
    }
    public WebElement getCostingSubtotal(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='estSubTotal']"));
    }
    public WebElement getCostingWipSource(int location){
        return driver.findElement(By.xpath("//span[text() = 'Costing Rate']/parent::div/parent::div/parent::div/following-sibling::div//descendant::div[@role= 'row' and @row-index = '"+location+"']//div[@col-id ='wipSourceType']"));
    }
}
