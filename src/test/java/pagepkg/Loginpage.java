package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {

    WebDriver driver;

    @FindBy(xpath="/html/body/div[3]/div/div/div/form/div[1]/input")
    WebElement username;

    @FindBy(xpath="/html/body/div[3]/div/div/div/form/div[2]/input")
    WebElement password;

    @FindBy(xpath="/html/body/div[3]/div/div/div/form/input[2]")
    WebElement login;

    public Loginpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setvalues(String uname, String pwd) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(username));
        username.sendKeys(uname);
        password.sendKeys(pwd);
    }

    public void loginbutton()
    {
        login.click();
    }
    
}
