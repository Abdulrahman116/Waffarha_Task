package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandling;

public class HomePage extends MethodHandling{


    private By searchTextBox = By.id("searchbox_input");
    private By TestNGtutorial = By.xpath("//span[normalize-space()='tutorial']");

    public HomePage(WebDriver driver) {
        super(driver);
    }
    public void insertTestNG(String TestNG){
        sendKeys(searchTextBox, TestNG);
    }

    public boolean isDisplayed(){

        waitForElement(TestNGtutorial, 10);
        return driver.findElement(TestNGtutorial).isDisplayed();
    }

}
