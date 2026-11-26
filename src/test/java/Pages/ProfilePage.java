package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage extends BaseTest {
    public ProfilePage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "userName-value")
    public WebElement profileName;

    @FindBy(css=".ms-auto.text-end.col-md-4.col-sm-12 button")
    public WebElement logoutButton;
}
