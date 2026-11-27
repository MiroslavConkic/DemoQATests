package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.ProfilePage;
import Pages.SidebarPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {
    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage();
        // HomePage cards: Elements | Forms | Alerts, Frame & Windows | Widgets | Interactions | Book Store Application
        sidebarPage = new SidebarPage();
        loginPage = new LoginPage();
        profilePage = new ProfilePage();

        homePage.clickOnCard("Book Store Application");
        sidebarPage.clickOnButton("Login");
    }

    @Test(priority=1)
    public void userCanLogIn(){

        String validUsername = excelReader.getStringData("LogIn", 1,0);
        String validPassword = excelReader.getStringData("LogIn", 1,1);
        String invalidCredential = excelReader.getStringData("LogIn", 1, 2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();
        Assert.assertEquals(profilePage.profileName.getText(), validUsername);
        Assert.assertEquals(profilePage.logoutButton.getText(), "Logout");
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/profile");
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
