package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ContactUsPage {
    private final WebDriver driver;
    private final By controlSelect = By.cssSelector(".form-control.form-control-select");
    private final By email = By.cssSelector("#email");
    private final By fileUpload = By.cssSelector("#file-upload");
    private final By contactMessage = By.cssSelector("#contactform-message");
    private final By submitButton = By.cssSelector("input[name$='submitMessage']");
    private final By alert = By.cssSelector(".alert");


    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillSubject() {
        Actions actions = new Actions(driver);
        actions.click(driver.findElement(controlSelect))
                .sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
    }

    public void fillEmail(String email) {
        Actions actions = new Actions(driver);
        actions.click(driver.findElement(this.email))
                .sendKeys(email + Keys.TAB).perform();
    }

    public void fillAttachment(String roadToFile) {
        driver.findElement(fileUpload)
                .sendKeys(roadToFile);
    }

    public void fillMessage(String message) {
        driver.findElement(contactMessage)
                .sendKeys(message);
    }

    public void submitButton() {
        driver.findElement(submitButton).click();
    }

    public boolean getPositiveAlert() {
        return driver.findElement(alert).getText()
                .contains("Your message has been successfully sent to our team.");
    }

    public boolean getNegativeAlert(){
        return driver.findElement(alert).getText().equals("The message cannot be blank.");
    }

}
