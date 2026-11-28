package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProfilePage extends BaseTest {
    public ProfilePage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "userName-value")
    public WebElement profileName;

    @FindBy(css=".ms-auto.text-end.col-md-4.col-sm-12 button")
    public WebElement logoutButton;

    @FindBy(id="gotoStore")
    public WebElement goToStoreButton;

    @FindBy(className = "mr-2")
    public List<WebElement> listOfBooksOnProfile;

    // Actions --------------------------------------------------

    public void clickOnGoToStoreButton(){
        goToStoreButton.click();
    }

    public boolean checkIfBookIsInTheList(String book){
        for(int i=0; i<listOfBooksOnProfile.size(); i++){
            if(listOfBooksOnProfile.get(i).getText().equals(book)){
                return true;
            }
        }
        return false;
    }
}
