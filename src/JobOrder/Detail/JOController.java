package JobOrder.Detail;

import Base.BaseTest;
import Enum.RoleType;
import JobOrder.Element.ElementJO;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class JOController extends BaseTest {
    RoleType Roletype;
    ElementJO Element = new ElementJO(driver);

    public static String ChoosePICDocumentStaff(String type) {
        String staff;
        if (type.equals("IMPORT")) {
            return "Import-autotest"; //name của staff import
        }
        if (type.equals("EXPORT")) {
            return "export-autotest";
        }
        return null;
    }

    public static String ChoosePICLogStaff() {
        return "log-autotest";
    }

    public static String JOStatus() {
        List<WebElement> elements;
        List<String> statuslist = new ArrayList<>(Arrays.asList("Draft", "Pending", "Active","Declined"));
        for (String status : statuslist) {
            elements = driver.findElements(By.xpath("//span[text() = '" + status + "']"));
            if (elements.size() > 0) {
                return status;
            }
        }
        return "";

    }
}
