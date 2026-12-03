package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class Baseclass {

    public WebDriver driver;

    @BeforeMethod
    public void setup()
    {
        driver = new ChromeDriver();

        driver.get("https://keralaproperty.in/member/login/");

        driver.manage().window().maximize();
    }

    @AfterMethod
    public void teardown()
    {
        driver.quit();
    }
}
