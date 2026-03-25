package JobOrder.Detail;

//import JobOrder.Element.ElementJOBtn;
import JobOrder.Element.ElementJO;
import JobOrder.Element.ElementJOBtn;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import Enum.PersonInCharge;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class JOControllerPending extends JobOrderDetails {

    JOController joController = new JOController();
    ElementJOBtn elementJOBtn = new ElementJOBtn(driver);
    ElementJO ElementJO = new ElementJO(driver);


    List<WebElement> elements;

    public void unsendJO() {
        if (joController.JOStatus().equals("Pending")) {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            elementJOBtn.btn_action().click();
            wait.until(ExpectedConditions.elementToBeClickable(elementJOBtn.btn_Unsend()));
            elementJOBtn.btn_Unsend().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'Are you sure you want to unsend this Job Order?']")));
            elementJOBtn.btn_ok().click();
            //Có 2 pic và có đủ status
            if(checknullstatusPIC("DOC") && checknullstatusPIC("SERVICE")){
                if(ElementJO.statusPICdoc().getText().equals("PENDING") && ElementJO.statusPICdoc().getText().equals("PENDING")){
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Unsend Job Order successfully')]")));
                }else {
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'PIC Status must not be approved1')]")));
                }
            }else if(checknullstatusPIC("DOC")){
                if(ElementJO.statusPICdoc().getText().equals("PENDING")){  //Chỉ có pic docs
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Unsend Job Order successfully')]")));
                }else {
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'PIC Status must not be approved2')]")));
                }
            }else if (checknullstatusPIC("SERVICE")){   //Chỉ có pic service
                if(ElementJO.statusPICservice().getText().equals("PENDING")){
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Unsend Job Order successfully')]")));
                }else {
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'PIC Status must not be approved3')]")));
                }
            }

        }
    }


    public boolean checknullstatusPIC(String PICType) {
        String text = "DOC".equals(PICType)
                ? PersonInCharge.PIC_DOCUMENT.getDisplay()
                : PersonInCharge.PIC_SERVICE.getDisplay();
        return !driver.findElements(By.xpath("//span[text() = '" + text + "']/parent::div//following-sibling::div/span")).isEmpty();
    }
}
