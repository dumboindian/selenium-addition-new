package com.example.selenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class AdditionTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        // Automatically setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // wait for elements
    }

    @Test
    public void testAddition() {
        // Open the JSP page (corrected path)
        driver.get("file:///S:/selenium-addition-new/src/main/webapp/index.html");

        // Locate input fields
        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement result = driver.findElement(By.id("result"));
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add']"));

        // Enter numbers
        num1.sendKeys("15");
        num2.sendKeys("27");

        // Click Add button
        addButton.click();

        // Verify result
        String sum = result.getAttribute("value");
        assertEquals("42", sum);
        System.out.println("Addition result is: " + sum);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}