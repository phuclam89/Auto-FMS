package JobOrder;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ElementJODynamic {
    private WebElement getTypeExport() {
        return TypeExport;
    }

    private WebElement getTypeImport() {
        return TypeImport;
    }


    private WebElement TypeExport;
    private WebElement TypeImport;

    public WebElement getRequiredPol() {
        return RequiredPol;
    }

    public WebElement getRequiredPod() {
        return RequiredPod;
    }

    public WebElement getRequiredEta() {
        return RequiredEta;
    }

    public WebElement getRequiredEtd() {
        return RequiredEtd;
    }

    private WebElement RequiredPol;
    private WebElement RequiredPod;
    private WebElement RequiredEta;
    private WebElement RequiredEtd;
    public ElementJODynamic(ChromeDriver driver, String type) {
        RequiredPol = driver.findElement(By.xpath("//label[@id='pol-label']/span"));
        RequiredPod = driver.findElement(By.xpath("//label[@id='pod-label']/span"));
    }
}

