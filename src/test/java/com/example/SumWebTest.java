package com.example;

import org.junit.*;
import static org.junit.Assert.assertEquals;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SumWebTest {

    private WebDriver driver;
    private String fileUrl;

    @Before
    public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);

        java.net.URL res = this.getClass().getClassLoader().getResource("sum.html");
        if (res == null) throw new RuntimeException("sum.html not found in test resources!");
        fileUrl = res.toExternalForm();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    private String runOnce(String a, String b) throws InterruptedException {
        driver.get(fileUrl);

        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement calcBtn = driver.findElement(By.id("calcBtn"));
        WebElement result = driver.findElement(By.id("result"));

        num1.clear(); num1.sendKeys(a == null ? "" : a);
        num2.clear(); num2.sendKeys(b == null ? "" : b);
        calcBtn.click();

        Thread.sleep(300);
        return result.getText().trim();
    }

    @Test
    public void testPositiveNumbers() throws Exception {
        String out = runOnce("10", "20");
        assertEquals("Sum = 30", out);
    }

    @Test
    public void testEmptyInputsTreatAsZero() throws Exception {
        String out = runOnce("", "");
        assertEquals("Sum = 0", out);
    }

    @Test
    public void testNegativeNumbers() throws Exception {
        String out = runOnce("-5", "2");
        assertEquals("Sum = -3", out);
    }
}

