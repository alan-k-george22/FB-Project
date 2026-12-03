package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Loginpage;

public class Logintest extends Baseclass {

    @Test
    public void verifylogin()
    {
        Loginpage ob = new Loginpage(driver);

        ob.setvalues("alankgeorge2003@gmail.com", "alankg10");

        ob.loginbutton();
    }
}