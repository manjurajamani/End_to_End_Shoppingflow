package End_to_End_ShoppingFlow.Stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class EndtoEndTest {

    WebDriver driver;
    WebDriverWait wait;

    @Given("Open the Browser")
    public void Open_the_browser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
    }

    @When("Enter the link {string}")

    public void enterthelink(String url) throws InterruptedException{

        driver.get(url);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Continue shopping')]"))).click();
        } catch (Exception e) {
            // No bot-check page - continue normally
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(2000);
        }

    @Then("GIve te input as {string} in searchbar")
    public void giveTeInputAsInSearchbar(String item) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))).sendKeys(item);
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));

    }

    @And("Click Search")
    public void clickSearch() {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-search-submit-button"))).click();

    }
    @And("Click the Sort by dropdown")
    public void clickTheSortByDropdown() {
        // Amazon's Sort by is a custom dropdown (not a <select>) - click it, then click the option
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='a-button-text a-declarative']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("s-result-sort-select_1"))).click();
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Price: Low to High')]"))).click();
    }

    @And("Click the first laptop")
    public void clickTheFirstLaptop() {

        WebElement firstLaptop = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[data-component-type='s-search-result'] .a-text-normal")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstLaptop);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstLaptop);
    }

    @And("Click Add to Cart")
    public void clickAddToCart() {
        WebElement addToCart = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("add-to-cart-button-ubb")));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", addToCart);

        wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();

    }

    @Then("I should see the laptop in the cart")
    public void iShouldSeeTheLaptopInTheCart() {
        driver.findElement(By.id("nav-cart")).click();
        WebElement cartItem = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("span.sc-product-title")));
        System.out.println("Cart item: " + cartItem.getText());
        Assert.assertTrue(cartItem.isDisplayed());
    }
    @Then("Click Proceed to Checkout")
    public void clcikproceedtoCheckout(){

    WebElement clickcheckout = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("proceedToRetailCheckout")));

    clickcheckout.click();
}

}
