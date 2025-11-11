import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.*;

public class AutomationTest {
    WebDriver driver;
    WebDriverWait wait;

    String titleName="Myntra";
    String SearchTerm="Men T-Shirt";
    String BrandName="Puma";
    String PriceRange="₹500 – ₹1000";

    By SearchInput = By.xpath("//input[@class='desktop-searchBar']");
    By SearchBrand =By.xpath("//div[@class='filter-search-filterSearchBox']");
    By SearchCheckBox=By.xpath("(//label[@class='vertical-filters-label common-customCheckbox'])[1]");
    By FirstElement=By.xpath("//div[@class='product-imageSliderContainer']//picture[@class='img-responsive'][1]");
    By SearchBrandBox=By.xpath("//input[@class='filter-search-inputBox']");
    By productTitle=By.xpath("//h1[@class='pdp-title']");
    By productPrice=By.xpath("//p[@class='pdp-discount-container']//span[@class='pdp-price']");
    By ProductNameLocator=By.xpath("//div[@class='search-searchProductsContainer row-base']");
    String ProductToFind="//div[@class='product-productMetaInfo']//h3[@class='product-brand']";

    By slideLeft=By.id("rootRailThumbLeft");
    By slideRight=By.id("rootRailThumbRight");

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    @Test
    public void AutoTesting() throws InterruptedException {
        driver.get("https://www.myntra.com");
        Actions actions = new Actions(driver);

        Assert.assertTrue(driver.getTitle().contains(titleName),"Title name is different");

        WebElement searchBox=driver.findElement(SearchInput);
        searchBox.sendKeys(SearchTerm );
        Thread.sleep(2000);
        searchBox.sendKeys(Keys.ENTER);


        WebElement brandBox=wait.until(ExpectedConditions.elementToBeClickable(SearchBrand));
        brandBox.click();

        WebElement searchBrandBox=wait.until(ExpectedConditions.visibilityOfElementLocated(SearchBrandBox));
        searchBrandBox.sendKeys(BrandName);

        WebElement checkBox=wait.until(ExpectedConditions.visibilityOfElementLocated(SearchCheckBox));
        checkBox.click();
        Thread.sleep(2000);


        WebElement minHandle = wait.until(ExpectedConditions.visibilityOfElementLocated(slideLeft));
        WebElement maxHandle = wait.until(ExpectedConditions.visibilityOfElementLocated(slideRight));


        actions.clickAndHold(minHandle).moveByOffset(4, 0).release().build().perform();

        actions.clickAndHold(maxHandle).moveByOffset(-186,0).release().build().perform();

        Thread.sleep(5000);

        wait.until(ExpectedConditions.presenceOfElementLocated(ProductNameLocator));

        List<WebElement> restaurantNames = driver.findElements(ProductNameLocator);

        boolean isFound = false;
        for (WebElement nameElement : restaurantNames) {
            if (nameElement.getText().equalsIgnoreCase(ProductToFind)) {
                isFound = true;
                System.out.println("SUCCESS: Product" + ProductToFind + "' is listed!");
                break;
            }
        }

        if (!isFound) {
            System.out.println("FAILURE: Product name" + ProductToFind + " was not found in the results.");
        }

        WebElement firstResult=wait.until(ExpectedConditions.visibilityOfElementLocated(FirstElement));
        firstResult.click();

        switchToNewWindow(driver);

        WebElement ProductName=driver.findElement(productTitle);
        WebElement ProductPrice=driver.findElement(productPrice);

        System.out.println("The title of the product : "+ ProductName.getText());
        System.out.println("The price of the product : "+ProductPrice.getText());
        Thread.sleep(5000);
    }

    public void switchToNewWindow(WebDriver driver){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d-> d.getWindowHandles().size()>1);
        List<String> windows=new ArrayList<>(driver.getWindowHandles());
        String newWindow=windows.get(1);
        driver.switchTo().window(newWindow);
    }
    @AfterClass
    public void closeDriver(){
        if(driver!=null){
            driver.close();
        }
    }
}
