package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Addproppage;
import pagepkg.Loginpage;

public class Addproptest extends Baseclass {

    @Test
    public void addproperty()
    {
        Loginpage ob = new Loginpage(driver);
        ob.setvalues("alankgeorge2003@gmail.com", "alankg10");
        ob.loginbutton();

        Addproppage ob1 = new Addproppage(driver);
        ob1.clickAddproperty();
    }
}