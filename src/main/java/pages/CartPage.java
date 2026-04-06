package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage{

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "a[class='text-primary-darkBlue text-lg font-semibold hover:underline']")
    private WebElement selectedCourse;


    public String SelectedCourseName(){
        return selectedCourse.getText();
    }
}
