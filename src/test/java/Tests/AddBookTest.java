package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddBookTest extends BaseTest {
    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage();
        // HomePage cards: Elements | Forms | Alerts, Frame & Windows | Widgets | Interactions | Book Store Application
        sidebarPage = new SidebarPage();
        loginPage = new LoginPage();
        profilePage = new ProfilePage();
        bookPage = new BookPage();

        homePage.clickOnCard("Book Store Application");
        sidebarPage.clickOnButton("Login");

        String validUsername = excelReader.getStringData("LogIn", 1,0);
        String validPassword = excelReader.getStringData("LogIn", 1,1);
        String invalidCredential = excelReader.getStringData("LogIn", 1, 2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();

        profilePage.clickOnGoToStoreButton();
    }

    @Test(priority=1)
    public void userCanLogIn() throws InterruptedException {
        String book = "Speaking JavaScript";
        sidebarPage.clickOnBookTitle(book);
        Assert.assertEquals(bookPage.bookTitle.getText(), book);
        bookPage.clickOnAddToCollectionButton();
        driver.navigate().refresh();
        sidebarPage.clickOnButton("Profile");

        Assert.assertTrue(profilePage.checkIfBookIsInTheList(book));
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
