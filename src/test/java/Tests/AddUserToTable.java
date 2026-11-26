package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.SidebarPage;
import Pages.WebTablesPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddUserToTable extends BaseTest {

    public int defaultNumOfUsers;

    public String firstName = "Miroslav";
    public String lastName = "Conkic";
    public String email = "test@test.com";
    public String age = "43";
    public String salary = "85000";
    public String department = "department1";

    public int newNumOfUsers;
    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.navigate().to("https://demoqa.com/");

        // HomePage cards: Elements | Forms | Alerts, Frame & Windows | Widgets | Interactions | Book Store Application
        homePage = new HomePage();
        sidebarPage = new SidebarPage();
        webTablesPage = new WebTablesPage();

        homePage.clickOnCard("Elements");
        sidebarPage.clickOnButton("Web Tables");

        // Get current number of users in table for later assertation
        defaultNumOfUsers = webTablesPage.listOfUsers.size();
        scrollToElement(webTablesPage.addNewUserButton);

    }

    @Test(priority = 1)
    public void addUserToTable(){
        webTablesPage.clickOnAddNewUserButton();
        webTablesPage.inputFirstName(firstName);
        webTablesPage.inputLastName(lastName);
        webTablesPage.inputAge(age);
        webTablesPage.inputEmail(email);
        webTablesPage.inputSalary(salary);
        webTablesPage.inputDepartment(department);
        webTablesPage.clickOnSubmitButton();

        Assert.assertTrue(webTablesPage.listOfUsers.size() == defaultNumOfUsers+1);
        //System.out.println(webTablesPage.getLastUser().getText());
        Assert.assertEquals(webTablesPage.getLastUser().getText(), firstName+" "+lastName+" "+age+" "+email+" "+salary+" "+department);
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
