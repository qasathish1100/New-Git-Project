package org.git;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Loginpage {

    public static void main(String[] args) {

        // Step 1: Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\VSS00\\eclipse-workspaceSK\\Git\\ChromeDriver\\chromedriver.exe");

        // Step 2: Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            System.out.println("Opening the login page...");
            driver.get("https://www.saucedemo.com/");

            // Step 3: Explicit wait
            WebDriverWait wait = new WebDriverWait(driver, (10));

            // ======= TEST 1: Valid Login =======
            performLogin(driver, wait, "standard_user", "secret_sauce");

            // Verify successful login
            WebElement productLabel = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("title")));
            System.out.println("Login Verified: " + productLabel.getText());

            // ======= LOGOUT =======
            logout(driver, wait);

            // ======= TEST 2: Invalid Login =======
            performLogin(driver, wait, "invalid_user", "wrong_pass");

            // Check error message
            WebElement errorMsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
            System.out.println("Error Message Displayed: " + errorMsg.getText());

        } catch (Exception e) {
            e.printStackTrace();
            // Optionally, capture screenshot here
        } finally {
            driver.quit();
        }
    }

    // ===== Helper Method: Perform Login =====
    public static void performLogin(WebDriver driver, WebDriverWait wait, String usernameText, String passwordText) {
        System.out.println("Entering username: " + usernameText);
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        WebElement password = driver.findElement(By.id("password"));
        username.clear();
        username.sendKeys(usernameText);
        password.clear();
        password.sendKeys(passwordText);

        System.out.println("Clicking Login button...");
        WebElement loginBtn = driver.findElement(By.id("login-button"));
        loginBtn.click();
    }

    // ===== Helper Method: Logout =====
    public static void logout(WebDriver driver, WebDriverWait wait) {
        System.out.println("Performing logout...");
        WebElement menuBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-burger-menu-btn")));
        menuBtn.click();

        WebElement logoutLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));
        logoutLink.click();
        System.out.println("Logout Successful!");
    }
}