package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class MainPage {
    private final WebDriver driver;
    private String url = "http://192.168.22.245/contact-us";

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToContactUsPage() {
        driver.get(url);
    }

    public boolean isProductExists(String name) {
        return driver.findElement(By.xpath("//a[text()='" + name + "']")).isDisplayed();
    }

    public void navigateToSearch(String name) {
        Actions actions = new Actions(driver);
        actions.click(driver.findElement(By.cssSelector("input[aria-label$='Search']")))
                .sendKeys(name + Keys.ENTER).perform();
    }

    public void openProduct(String name) {
        Actions actions = new Actions(driver);
        actions.click(driver.findElement(By.xpath("//a[text()='Hummingbird printed t-shirt']"))).perform();
    }


}
