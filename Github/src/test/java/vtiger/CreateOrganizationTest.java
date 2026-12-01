
package vtiger;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

import practice.genericUtility.File_Utility;
import practice.objectRepository.CreateOrganization;

public class CreateOrganizationTest {

    WebDriver driver;

    CreateOrganization orgPage;

    @BeforeMethod
    public void launchBrowserAndLogin() throws Throwable {

        // Create object of File Utility
        File_Utility fUtil = new File_Utility();

        // Fetch data from properties file
        String browser =
                fUtil.getDataFromPropertiesFile("browser");

        String url =
                fUtil.getDataFromPropertiesFile("url");

        String username =
                fUtil.getDataFromPropertiesFile("username");

        String password =
                fUtil.getDataFromPropertiesFile("password");

        // Launch browser
        if (browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {

            driver = new FirefoxDriver();

        } else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else {

            driver = new ChromeDriver();
        }

        // Browser settings
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(20));

        // Launch Vtiger CRM
        driver.get(url);

        // Login to application
        driver.findElement(By.name("user_name"))
                .sendKeys(username);

        driver.findElement(By.name("user_password"))
                .sendKeys(password);

        driver.findElement(By.id("submitButton"))
                .click();

        // Initialize POM class
        orgPage = new CreateOrganization(driver);
    }


    @Test
    public void createOrganizationTest() throws Throwable {

        // Fetch organization name from properties file
        File_Utility fUtil = new File_Utility();

        String orgName =
                fUtil.getDataFromPropertiesFile("organizationName");

        // Generate random number
        Random random = new Random();

        int randomInt = random.nextInt(1000);

        orgName = orgName + randomInt;

        // Navigate to Organizations
        orgPage.clickOrganizationsLink();

        // Click Create Organization
        orgPage.clickCreateOrganizationButton();

        // Enter Organization Name
        orgPage.enterOrganizationName(orgName);

        // Save Organization
        orgPage.clickSaveButton();

        // Verify Header Message
        String headerInfo =
                orgPage.getOrganizationHeader();

        Assert.assertTrue(
                headerInfo.contains(orgName),
                "Organization Header verification failed"
        );

        // Verify Organization Name
        String actualOrgName =
                orgPage.getOrganizationNameInfo();

        Assert.assertEquals(
                actualOrgName,
                orgName,
                "Organization Name verification failed"
        );

        System.out.println(
                orgName + " is created successfully"
        );
    }


    @AfterMethod
    public void closeBrowser() {

        if (driver != null) {

            driver.quit();
        }
    }
}
