package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swaglogin {
	WebDriver driver;

    // with pagefactory

    @FindBy(xpath="//*[@id=\"user-name\"]") 
    WebElement user;

    @FindBy(xpath="//*[@id=\"password\"]") 
    WebElement pass;

    @FindBy(xpath="//*[@id=\"login-button\"]") 
    WebElement log;

    public Swaglogin(WebDriver driver) { // constructor
        this.driver = driver;
        PageFactory.initElements(driver, this); // initialise each web elements
    }

    public void setvalues(String email, String password) {
        user.sendKeys(email);
        pass.sendKeys(password);
    }

    public void login() {
        log.click();
    }

}
