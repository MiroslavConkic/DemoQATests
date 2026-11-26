package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {
    public LoginPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="userName")
    public WebElement userNameField;

    @FindBy(id="password")
    public WebElement passwordField;

    @FindBy(id="login")
    public WebElement loginButton;

    // Actions -----------------------------------------

    public void inputUsername(String username){
        userNameField.clear();
        userNameField.sendKeys(username);
    }

    public void inputPassword(String password){
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickOnLoginButton(){
        loginButton.click();
    }
}
