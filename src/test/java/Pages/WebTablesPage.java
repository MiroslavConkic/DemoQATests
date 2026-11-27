package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class WebTablesPage extends BaseTest {

    public WebTablesPage(){
        PageFactory.initElements(driver, this);
    }


    @FindBy(css=".-striped.-highlight.table.table-striped.table-bordered.table-hover tbody tr")
    public List<WebElement> listOfUsers;

    @FindBy(id="addNewRecordButton")
    public WebElement addNewUserButton;

    @FindBy(id="firstName")
    public WebElement userFirstNameField;

    @FindBy(id="lastName")
    public WebElement userLastNameField;

    @FindBy(id="userEmail")
    public WebElement userEmailField;

    @FindBy(id="age")
    public WebElement userAgeField;

    @FindBy(id="salary")
    public WebElement userSalaryField;

    @FindBy(id="department")
    public WebElement userDepartmentField;

    @FindBy(css="#userForm button")
    public WebElement submitButton;

    @FindBy(css=".pagination .form-control option")
    public List<WebElement> paginationDropdown;


    // Actions ------------------------------------------------------------
    public WebElement getLastUser(){
        return listOfUsers.getLast();
    }
    public void clickOnAddNewUserButton(){
        addNewUserButton.click();
    }
    public void inputFirstName(String firstName){
        userFirstNameField.clear();
        userFirstNameField.sendKeys(firstName);
    }
    public void inputLastName(String lastName){
        userLastNameField.clear();
        userLastNameField.sendKeys(lastName);
    }
    public void inputEmail(String email){
        userEmailField.clear();
        userEmailField.sendKeys(email);
    }
    public void inputAge(String age){
        userAgeField.clear();
        userAgeField.sendKeys(age);
    }
    public void inputSalary(String salary){
        userSalaryField.clear();
        userSalaryField.sendKeys(salary);
    }
    public void inputDepartment(String department){
        userDepartmentField.clear();
        userDepartmentField.sendKeys(department);
    }
    public void clickOnSubmitButton(){
        submitButton.click();
    }

    public void clickOnPaginationDropdown(int x){
        paginationDropdown.get(x).click();
    }

}
