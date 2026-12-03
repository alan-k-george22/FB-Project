package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Addfillpage {

    WebDriver driver;

    @FindBy(id="proptype")
    WebElement propertyfor;

    @FindBy(id="listtype")
    WebElement listingplan;
    
    @FindBy(xpath="//*[@id=\"proplabel\"]")
    WebElement propertylabel;

    @FindBy(id="propcategory")
    WebElement category;

    @FindBy(xpath="//*[@id=\"propcost\"]")
    WebElement expectedprice;
    
    @FindBy(xpath="//*[@id=\"propbeds\"]")
    WebElement beds;

    @FindBy(xpath="//*[@id=\"propbaths\"]")
    WebElement baths;

    @FindBy(id="district")
    WebElement district;

    @FindBy(id="proplocation")
    WebElement location;
    
    @FindBy(id="propaddress")
    WebElement Address;
    
    @FindBy(id="introlabel")
    WebElement title;


   @FindBy(xpath = "//iframe[contains(@class,'wysihtml5-sandbox')]")
   WebElement summaryframe;
    
    @FindBy(id="userfile")
    WebElement propertyphoto;

    @FindBy(id="sub_frmproperty")
    WebElement submit;


    public Addfillpage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    public void selectPropertyFor()
    {
        Select s = new Select(propertyfor);
        s.selectByVisibleText("Rental");
    }

    public void selectListingPlan()
    {
        Select s = new Select(listingplan);
        s.selectByVisibleText("Featured Listing");
    }
    public void setPropertyLabel(String label)
    {
        propertylabel.sendKeys(label);
    }
    public void selectCategory(String value)
    {
        Select s = new Select(category);
        s.selectByVisibleText(value);
    }
    public void setExpectedPrice(String price)
    {
        expectedprice.sendKeys(price);
        
        
        
    }
    public void setBeds(String value)
    {
        beds.sendKeys(value);
    }

    public void setBaths(String value)
    {
        baths.sendKeys(value);
    }

    public void selectDistrict(String value)
    {
        Select s = new Select(district);
        s.selectByVisibleText(value);
    }

    public void selectLocation(String value)
    {
        Select s = new Select(location);
        s.selectByVisibleText(value);
    }
    
    public void setAddress(String address)
    {
        Address.sendKeys(address);
    }
    public void setTitle(String value) {
        title.clear();
        title.sendKeys(value);
    }

    public void setSummary(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(summaryframe));

        WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//body[@contenteditable='true']")));
        body.click();
        body.sendKeys(value);

        driver.switchTo().defaultContent();
        title.click();   // blur trigger cheyyan, textarea-yilekku sync aakum
    }
    public void uploadPhoto(String path)
    {
    	propertyphoto.sendKeys(path);
    }
    public void clickSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submit));
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});", submit);
        try {
            submit.click();
        } catch (ElementNotInteractableException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
        }

    }
}