package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Loginpage;
import pagepkg.Addfillpage;
import pagepkg.Addproppage;

public class Addfilltest extends Baseclass {

    @Test
    public void fillproperty() throws InterruptedException
    {
        // Login
        Loginpage ob1 = new Loginpage(driver);

        ob1.setvalues("alankgeorge2003@gmail.com", "alankg10");

        ob1.loginbutton();

        Thread.sleep(3000);

        // Add Property
        Addproppage ob2 = new Addproppage(driver);

        ob2.clickAddproperty();

        Thread.sleep(2000);

        // Fill Property
        Addfillpage ob = new Addfillpage(driver);

        ob.selectPropertyFor();

        ob.selectListingPlan();

        ob.setPropertyLabel("Beautiful House");

        ob.selectCategory("Rooms");

        ob.setExpectedPrice("5000000");

        ob.selectDistrict("Thiruvananthapuram");

        Thread.sleep(3000);

        ob.selectLocation("Varkala");

        ob.setAddress("Varadakshina paivelikunnam vattiyaro po nabaikulam");

        ob.setTitle("Beautiful House");

        ob.setSummary("Beautiful house with all modern facilities.");

        ob.uploadPhoto("/Users/alankgeorge/Desktop/Screenshot 2026-08-27 at 23.58.06.png");

        ob.clickSubmit();

        Thread.sleep(3000);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println("Property submitted successfully");
    }
}