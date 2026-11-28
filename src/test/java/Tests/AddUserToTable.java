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

    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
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
        // Choose maximum number of users per page (pagination)
        webTablesPage.clickOnPaginationDropdown(4);

        int numOfUsers = 10;
        for (int i = 1; i<= excelReader.getLastRow("AddToTable"); i++){

            String firstName = excelReader.getStringData("AddToTable", i,0);
            String lastName = excelReader.getStringData("AddToTable", i,1);
            String email = excelReader.getStringData("AddToTable", i,2);
            String age = excelReader.getStringData("AddToTable", i,3);
            String salary = excelReader.getStringData("AddToTable", i,4);
            String department = excelReader.getStringData("AddToTable", i,5);

            webTablesPage.clickOnAddNewUserButton();
            webTablesPage.inputFirstName(firstName);
            webTablesPage.inputLastName(lastName);
            webTablesPage.inputAge(age);
            webTablesPage.inputEmail(email);
            webTablesPage.inputSalary(salary);
            webTablesPage.inputDepartment(department);
            webTablesPage.clickOnSubmitButton();

            Assert.assertEquals(webTablesPage.getLastUser().getText(), firstName+" "+lastName+" "+age+" "+email+" "+salary+" "+department);
        }

        Assert.assertTrue(webTablesPage.listOfUsers.size() == defaultNumOfUsers+numOfUsers);
    }

    @AfterMethod
    public void afterMethod(){
        driver.manage().deleteAllCookies();
        //driver.quit();
    }
}
