package JobOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementJO {
    //Các element nhập
    ChromeDriver driver;
    public ElementJO(ChromeDriver driver){
        this.driver = driver;
        type = driver.findElement(By.xpath("//input[@name = 'type']//preceding-sibling::div"));
        department_PICTransport = driver.findElement(By.xpath("//input[@id = 'picTransport.department']"));
        JobList = driver.findElement(By.xpath("//div[text()='Job Order']/parent::a/parent::li"));
        Checkbox_Destination_inland_transport = driver.findElement(By.xpath("//div[@name = 'desIsTransport']"));
        Checkbox_Origin_inland_transport = driver.findElement(By.xpath("//div[@name = 'originIsTransport']"));
        Mode = driver.findElement(By.xpath("//label[@id='freightMode-label']/parent::div//preceding-sibling::div"));
        ShipmentType = driver.findElement(By.xpath("//input[@id ='shipmentType']"));
        if(!Mode.getText().equals("AIR"))
        {
            Cont_Mode = driver.findElement(By.xpath("//div[@id='contMode']"));
        }
        Pol = driver.findElement(By.xpath("//input[@id='pol']"));
        Pod = driver.findElement(By.xpath("//input[@id='pod']"));
        Etd = driver.findElement(By.xpath("//input[@id='polEtd']"));
        Eta = driver.findElement(By.xpath("//input[@id='podEta']"));
        hblNo = driver.findElement(By.xpath("//input[@id ='hblNo']"));
        BookingClient = driver.findElement(By.xpath("//input[@id ='bookingClient']"));
        ConsigneeName = driver.findElement(By.xpath("//label[@id ='consignee-label' and text() = 'Name']//following-sibling::div//child::input[@id ='consignee']"));
        ConsigneeCode = driver.findElement(By.xpath("//label[@id ='consignee-label' and text() = 'Code']//following-sibling::div//child::input[@id ='consignee']"));
        ARCode = driver.findElement(By.xpath("//label[@id ='accountReceivable-label' and text() = 'Code']//following-sibling::div//child::input[@id ='accountReceivable']"));
        ARName = driver.findElement(By.xpath("//label[@id ='accountReceivable-label' and text() = 'Name']//following-sibling::div//child::input[@id ='accountReceivable']"));
        PICDocsName = driver.findElement(By.xpath("//label[@id ='personInCharges.5.staff-label' and text() = 'Name']//following-sibling::div//child::input[@id ='personInCharges.5.staff']"));
        PICLogsName = driver.findElement(By.xpath("//label[@id ='personInCharges.4.staff-label' and text() = 'Name']//following-sibling::div//child::input[@id ='personInCharges.4.staff']"));
        PICDocsDepartment = driver.findElement(By.xpath("//label[@id ='personInCharges.5.department-label' and text() = 'Department']//following-sibling::div//child::input[@id ='personInCharges.5.department']"));
        PICLogsDepartment = driver.findElement(By.xpath("//label[@id ='personInCharges.4.department-label' and text() = 'Department']//following-sibling::div//child::input[@id ='personInCharges.4.department']"));
    }
    public WebElement getType() {
        return driver.findElement(By.xpath("//input[@name = 'type']//preceding-sibling::div"));
    }

    private WebElement type;

    public WebElement getDepartment_PICTransport() {
        return department_PICTransport;
    }

    public WebElement getJobList() {
        return JobList;
    }

    private WebElement JobList;

    private WebElement department_PICTransport;

    public WebElement getCheckbox_Destination_inland_transport() {
        return Checkbox_Destination_inland_transport;
    }

    private WebElement Checkbox_Destination_inland_transport;

    public WebElement getCheckbox_Origin_inland_transport() {
        return Checkbox_Origin_inland_transport;
    }

    private WebElement Checkbox_Origin_inland_transport;

    public WebElement getMode() {
        return Mode;
    }

    private WebElement Mode;

    public WebElement getCont_Mode() {
        return Cont_Mode;
    }

    private WebElement Cont_Mode;

    public WebElement getPol() {
        return Pol;
    }

    public WebElement getPod() {
        return Pod;
    }

    private WebElement Pol;
    private WebElement Pod;
    private WebElement Etd;

    public WebElement getEtd() {
        return Etd;
    }

    public WebElement getEta() {
        return Eta;
    }

    private WebElement Eta;

    public WebElement getHblNo() {
        return hblNo;
    }

    private WebElement hblNo;
    private WebElement BookingClient;
    private WebElement ConsigneeCode;
    private WebElement ConsigneeName;
    private WebElement ARCode;

    public WebElement getARName() {
        return ARName;
    }

    public WebElement getARCode() {
        return ARCode;
    }

    public WebElement getBookingClient() {
        return BookingClient;
    }

    public WebElement getConsigneeCode() {
        return ConsigneeCode;
    }

    public WebElement getConsigneeName() {
        return ConsigneeName;
    }

    private WebElement ARName;

    public WebElement getPICDocsName() {
        return PICDocsName;
    }

    public WebElement getPICLogsDepartment() {
        return PICLogsDepartment;
    }

    public WebElement getPICLogsName() {
        return PICLogsName;
    }

    public WebElement getPICDocsDepartment() {
        return PICDocsDepartment;
    }

    private WebElement PICDocsName;
    private WebElement PICLogsName;
    private WebElement PICDocsDepartment;
    private WebElement PICLogsDepartment;

    public WebElement getShipmentType() {
        return ShipmentType;
    }

    private WebElement ShipmentType;





}

