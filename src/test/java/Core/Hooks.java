package Core;

import Reusablefile.Driverfactory;
import Reusablefile.UtilityClass;
import Reusablefile.Driverfactory;
import Reusablefile.UtilityClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;

public class Hooks
{

    @Before
    public void openBrowser() throws IOException
    {
        Driverfactory.initializeBrowser("chrome");
    }

    @After
    public void closeBrowser(Scenario sce) throws IOException {
        if (sce.isFailed())
        {
            Reusablefile.UtilityClass.captureSS(sce);
        }

        Driverfactory.driver.quit();
    }

}
