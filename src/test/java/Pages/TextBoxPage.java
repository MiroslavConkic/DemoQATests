package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class TextBoxPage extends BaseTest {
    public TextBoxPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="userName")
    public WebElement userFullNameField;

    @FindBy(id="userEmail")
    public WebElement userEmailField;

    @FindBy(id="currentAddress")
    public WebElement userCurrentAddressField;

    @FindBy(id="permanentAddress")
    public WebElement userPermanentAddressField;

    @FindBy(css="#userForm button")
    public WebElement submitButton;

    @FindBy(css="#output p")
    public List<WebElement> outputInfo;

    // Actions -------------------------------------

    public void inputFullName(String fullName){
        userFullNameField.clear();
        userFullNameField.sendKeys(fullName);
    }

    public void inputEmail(String email){
        userEmailField.clear();
        userEmailField.sendKeys(email);
    }

    public void inputCurrentAddress(String currentAddress){
        userCurrentAddressField.clear();
        userCurrentAddressField.sendKeys(currentAddress);
    }

    public void inputPermanentAddress(String permanentAddress){
        userPermanentAddressField.clear();
        userPermanentAddressField.sendKeys(permanentAddress);
    }

    public void clickSubmitButton(){
        submitButton.click();
    }
}
