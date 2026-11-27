package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.SidebarPage;
import Pages.TextBoxPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TextBoxTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
         driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
         driver.navigate().to("https://demoqa.com/");

         homePage = new HomePage();
         sidebarPage = new SidebarPage();
         textBoxPage = new TextBoxPage();

         homePage.clickOnCard("Elements");
         sidebarPage.clickOnButton("Text Box");
     }

    @Test(priority=1)
    public void testBoxTest(){
        String fullName = excelReader.getStringData("TextBox", 1,0);
        String email = excelReader.getStringData("TextBox", 1,1);
        String currentAddress = excelReader.getStringData("TextBox", 1,2);
        String permanentAddress = excelReader.getStringData("TextBox", 1,3);

        textBoxPage.inputFullName(fullName);
        textBoxPage.inputEmail(email);
        textBoxPage.inputCurrentAddress(currentAddress);
        textBoxPage.inputPermanentAddress(permanentAddress);
        textBoxPage.clickSubmitButton();

        Assert.assertTrue(textBoxPage.outputInfo.get(0).getText().contains(fullName));
        Assert.assertTrue(textBoxPage.outputInfo.get(1).getText().contains(email));
        Assert.assertTrue(textBoxPage.outputInfo.get(2).getText().contains(currentAddress));
        Assert.assertTrue(textBoxPage.outputInfo.get(3).getText().contains(permanentAddress));


     }

     @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
     }
}
