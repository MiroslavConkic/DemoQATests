package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SidebarPage extends BaseTest {

    public SidebarPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "text")
    public List<WebElement> sidebarButtons;

    @FindBy(className = "mr-2")
    public List<WebElement> listOfBooks;

    // Actions ---------------------------------------------

    public void clickOnButton(String buttonName) throws InterruptedException {
        for(int i=0; i<sidebarButtons.size(); i++){
            if(sidebarButtons.get(i).getText().equals(buttonName)){
                scrollToElement(sidebarButtons.get(i));
                sidebarButtons.get(i).click();
            }
        }
    }

    public void clickOnBookTitle(String book){
        for(int i=0; i< listOfBooks.size(); i++){
            if(listOfBooks.get(i).getText().equals(book)){
                listOfBooks.get(i).click();
            }
        }
    }

}
