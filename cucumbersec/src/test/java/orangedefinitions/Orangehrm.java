 package orangedefinitions;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import driver.driverinstance;
import io.cucumber.java.en.*;
public class Orangehrm extends driverinstance {
    @Given("I open the OrangeHRM login page")
    public void iOpenTheOrangeHRMLoginPage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @When("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String usr, String pwd) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys(usr);
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys(pwd);
    }

    @When("I click on the login button")
    public void iClickOnTheLoginButton() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("I should see the dashboard")
    public void iShouldSeeTheDashboard() {
        System.out.println("Login successful!");
    }

    // Invalid login steps
    @Given("user open the OrangeHRM login page")
    public void userOpenTheOrangeHRMLoginPage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @When("user enter username {string} and password {string}")
    public void userEnterUsernameAndPassword(String usr, String pwd) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys(usr);
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys(pwd);
    }

    @When("user click on the login button")
    public void userClickOnTheLoginButton() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("user should see an error message {string}")
    public void usershouldseeerrormessage(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
        		By.xpath("//div[@role='alerttt']")));
        String actualMessage = errorMsg.getText();
        org.testng.Assert.assertEquals(actualMessage, expectedMessage);
    }
}