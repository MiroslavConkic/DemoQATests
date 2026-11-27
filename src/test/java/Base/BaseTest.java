package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.IOException;


public class BaseTest{

    public static WebDriver driver;
    public ExcelReader excelReader;
    public HomePage homePage;
    public SidebarPage sidebarPage;
    public LoginPage loginPage;
    public ProfilePage profilePage;
    public WebTablesPage webTablesPage;
    public TextBoxPage textBoxPage;

    @BeforeClass
    public void setUp() throws IOException {
        //WebDriverManager.chromedriver().setup();
        excelReader = new ExcelReader("/home/mire/Desktop/userData.xlsx");
    }

    @AfterClass
    public void afterClass(){

    }

    public void scrollToElement(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(1000);
    }

}
