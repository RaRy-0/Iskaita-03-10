import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import pageobjects.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductCheckTest extends BaseTest {
    MainPage main;

//    @ParameterizedTest
//    @CsvFileSource(resources = "/products.csv")
//    public void productSearching(String productName) {
//        main = new MainPage(driver);
//        if (main.isProductExists(productName)){
//            main.navigateToSearch(productName);
//            assertTrue(main.isProductExists(productName));
//            main.openProduct(productName);
//        }
//
//    }
    @ParameterizedTest
    @CsvFileSource(resources = "/products.csv")
    public void productSearching(String productName){
        main = new MainPage(driver);
        main.navigateToSearch(productName);
        main.openProduct(productName);
        assertTrue(main.isProductExists(productName));
    }
}
