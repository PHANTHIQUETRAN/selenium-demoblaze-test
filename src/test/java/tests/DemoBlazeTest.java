package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DemoBlazeTest {

    @Test
    public void testLaptopsCategory() {
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com");

        driver.findElement(By.linkText("Laptops")).click();

        // Chờ item xuất hiện
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-title")));

        // Lấy danh sách sản phẩm
        List<WebElement> laptopItems = driver.findElements(By.cssSelector(".card-title"));
        System.out.println("Laptop items found: " + laptopItems.size());
        //Assert có item xuất hiện
        Assert.assertTrue(laptopItems.size() > 0, "Laptop items should be displayed");

        driver.quit();
    }
}
