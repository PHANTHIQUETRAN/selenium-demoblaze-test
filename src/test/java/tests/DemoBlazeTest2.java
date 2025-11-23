package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
public class DemoBlazeTest2 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

    @Test
    public void testLaptopsCategory() {
        driver.get("https://www.demoblaze.com");
        // Click Laptops
        driver.findElement(By.linkText("Laptops")).click();
        // Chờ item xuất hiện
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-title")));
        // Lấy danh sách sản phẩm
        List<WebElement> laptopItems = driver.findElements(By.cssSelector(".card-title"));
        System.out.println("Laptop items found: " + laptopItems.size());
        //Assert có item xuất hiện
        Assert.assertTrue(laptopItems.size() > 0, "Laptop items should be displayed");
    }
}
