import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

class GeneratedSeleniumFunctionalTest {
    static void captureScreenshot(WebDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png",
                new ByteArrayInputStream(screenshot), ".png");
        } catch (Exception ignored) {}
    }

    @Test
    @Description("Navigate to /index.jsp and verify page content renders correctly")
    @Severity(SeverityLevel.NORMAL)
    void testNavigateToIndex() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/index.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement header = driver.findElement(By.tagName("h1"));
            assertEquals("Add Product", header.getText());
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    @Test
    @Description("Page /index.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    void testIndexPageLoads() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/index.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.findElement(By.tagName("body"));
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    @Test
    @Description("Submit product form with valid data")
    @Severity(SeverityLevel.NORMAL)
    void testSubmitProductForm() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/product-form.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement nameField = driver.findElement(By.name("name"));
            nameField.sendKeys("Test Product");
            WebElement priceField = driver.findElement(By.name("price"));
            priceField.sendKeys("99.99");
            driver.findElement(By.tagName("form")).submit();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement successMessage = driver.findElement(By.tagName("h1"));
            assertEquals("Product saved successfully", successMessage.getText());
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    @Test
    @Description("Submit product form with empty required fields")
    @Severity(SeverityLevel.CRITICAL)
    void testSubmitProductFormWithEmptyFields() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/product-form.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.findElement(By.tagName("form")).submit();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement errorMessage = driver.findElement(By.tagName("div"));
            assertEquals("Product name is required", errorMessage.getText());
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    @Test
    @Description("View product list page")
    @Severity(SeverityLevel.NORMAL)
    void testViewProductList() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/product-list.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement productListHeader = driver.findElement(By.tagName("h1"));
            assertEquals("Product Management", productListHeader.getText());
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    @Test
    @Description("Delete product")
    @Severity(SeverityLevel.NORMAL)
    void testDeleteProduct() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/product-list.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.findElement(By.linkText("Delete")).click();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement successMessage = driver.findElement(By.tagName("h1"));
            assertEquals("Product deleted successfully", successMessage.getText());
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    @Test
    @Description("View product details page")
    @Severity(SeverityLevel.NORMAL)
    void testViewProductDetails() {
        try (ChromeDriver driver = new ChromeDriver(getChromeOptions())) {
            driver.get("http://localhost:53374/product-list.jsp");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.findElement(By.linkText("Edit")).click();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement productDetailsHeader = driver.findElement(By.tagName("h1"));
            assertEquals("Edit Product", productDetailsHeader.getText());
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }

    private ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--remote-allow-origins=*");
        return options;
    }
}