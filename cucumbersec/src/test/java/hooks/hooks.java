 package hooks;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import driver.driverinstance;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
public class hooks extends driverinstance {
    @Before
    public void setUp(Scenario scenario) {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();  // Initialize shared driver
        driver.manage().window().maximize();
        System.out.println("==== Scenario Started: " + scenario.getName() + " ====");
    }
    @After
    public void aftersenario(Scenario scenario) {
        if (scenario.isFailed()) {

            Date currentdate = new Date();
            String SCRFILENAME = currentdate.toString().replace(" ", "-").replace(":", "-");

            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            try {
                FileUtils.copyFile(scrFile, new File("./FAILED1_SCR/" + SCRFILENAME + ".png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Screenshot saved!");
        }

        if (driver != null) {
            driver.quit();
        }
    }
}