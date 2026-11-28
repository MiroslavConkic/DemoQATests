package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookPage extends BaseTest {

    public BookPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(css="#title-wrapper #userName-value")
    public WebElement bookTitle;

    @FindBy(css=".text-right.fullButton #addNewRecordButton")
    public WebElement addToCollectionButton;

    // Actions -------------------------------------------------

    public void clickOnAddToCollectionButton(){
        addToCollectionButton.click();
    }
}
