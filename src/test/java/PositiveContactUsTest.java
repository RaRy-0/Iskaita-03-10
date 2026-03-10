import org.junit.jupiter.api.Test;
import pageobjects.ContactUsPage;
import pageobjects.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PositiveContactUsTest extends BaseTest {
    MainPage main;
    ContactUsPage contact;

    @Test
    public void allFieldsFilledCorrectly() {
        main = new MainPage(driver);
        contact = new ContactUsPage(driver);
        main.navigateToContactUsPage();
        contact.fillSubject();
        contact.fillEmail("your@email.com");
        contact.fillAttachment("C:\\Users\\D1PT\\Pictures\\Screenshots\\1.png");
        contact.fillMessage("Hello world!");
        contact.submitButton();
        assertTrue(contact.getPositiveAlert());
    }
}
