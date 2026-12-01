
package practice.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganization {

    // Constructor
    public CreateOrganization(WebDriver driver) {

        PageFactory.initElements(driver, this);
    }

    // Locators

    @FindBy(linkText = "Organizations")
    private WebElement organizationsLink;

    @FindBy(xpath = "//img[@title='Create Organization...']")
    private WebElement createOrganizationButton;

    @FindBy(name = "accountname")
    private WebElement organizationNameTextField;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveButton;

    @FindBy(xpath = "//span[@class='dvHeaderText']")
    private WebElement organizationHeader;

    @FindBy(xpath = "//span[@id='dtlview_Organization Name']")
    private WebElement organizationNameInfo;


    // Business Methods

    public void clickOrganizationsLink() {

        organizationsLink.click();
    }

    public void clickCreateOrganizationButton() {

        createOrganizationButton.click();
    }

    public void enterOrganizationName(String orgName) {

        organizationNameTextField.sendKeys(orgName);
    }

    public void clickSaveButton() {

        saveButton.click();
    }

    public String getOrganizationHeader() {

        return organizationHeader.getText();
    }

    public String getOrganizationNameInfo() {

        return organizationNameInfo.getText();
    }
}
