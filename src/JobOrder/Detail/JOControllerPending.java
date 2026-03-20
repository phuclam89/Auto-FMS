package JobOrder.Detail;

import JobOrder.Element.ElementJOBtn;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import Enum.PersonInCharge;

import java.util.List;

public class JOControllerPending extends JobOrderDetails {
    JOController joController = new JOController();
    List<WebElement> elements;

    public void unsendJO() {
        if (joController.JOStatus().equals("Pending")) {
            elementJOBtn.btn_action().click();
            wait.until(ExpectedConditions.elementToBeClickable(elementJOBtn.btn_Unsend()));
            elementJOBtn.btn_Unsend().click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'Are you sure you want to unsend this Job Order?']")));
            elementJOBtn.btn_ok().click();
            //Có 2 pic và có đủ status
            if(checknullstatusPIC("DOC") && checknullstatusPIC("SERVICE")){
                if(ElementJO.statusPICdoc().equals("PENDING") && ElementJO.statusPICdoc().equals("PENDING")){

                }
            }

            //Có pic service và có 1 status

            //Có pic docs và có 1 status

        }
    }


    public boolean checknullstatusPIC(String PICType) {
        String text = "DOC".equals(PICType)
                ? PersonInCharge.PIC_DOCUMENT.getDisplay()
                : PersonInCharge.PIC_SERVICE.getDisplay();
        return !driver.findElements(By.xpath("//span[text() = '" + text + "']/parent::div")).isEmpty();
    }
}
