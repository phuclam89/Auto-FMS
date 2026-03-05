package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Elementlogin {
    private WebElement email;
    private WebElement password;
    private WebElement btn_submit;


    public Elementlogin(ChromeDriver Element) {
         email = Element.findElement(By.xpath("//input[@name='email']"));
         password = Element.findElement(By.xpath("//input[@name='password']"));
         btn_submit = Element.findElement(By.xpath("//button[@type='submit']"));
    }

    public WebElement getEmail() {
        return email;
    }

    public WebElement getPassword() {
        return password;
    }

    public WebElement getBtn_submit() {
        return btn_submit;
    }
}
