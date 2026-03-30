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
            boolean hasDoc = checknullstatusPIC("DOC");
            boolean hasService = checknullstatusPIC("SERVICE");
            boolean isValid = false;
            if(hasDoc && hasService){
                isValid = ElementJO.statusPICdoc().getText().equals("PENDING") && ElementJO.statusPICservice().getText().equals("PENDING");;
            } else if (hasDoc) {
                isValid = ElementJO.statusPICdoc().getText().equals("PENDING");
            } else if (hasService) {
                isValid = ElementJO.statusPICservice().getText().equals("PENDING");
            }
            String noti = isValid
                    ? "Unsend Job Order successfully"
                    : "PIC Status must not be approved";
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'"+noti+"')]")));
        }
    }


    public boolean checknullstatusPIC(String PICType) {
        String text = "DOC".equals(PICType)
                ? PersonInCharge.PIC_DOCUMENT.getDisplay()
                : PersonInCharge.PIC_SERVICE.getDisplay();
        return !driver.findElements(By.xpath("//span[text() = '" + text + "']/parent::div//following-sibling::div/span")).isEmpty();
    }
}
