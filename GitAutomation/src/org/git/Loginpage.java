package org.git;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;

	public class Loginpage {

	    public static void main(String[] args) {

	        // Step 1: Set ChromeDriver path manually
	        System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\VSS00\\eclipse-workspaceSK\\Git\\ChromeDriver\\chromedriver.exe");

	        // Step 2: Launch Chrome browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        try {
	            System.out.println("Opening the login page...");

	            // Step 3: Navigate to website
	            driver.get("https://www.saucedemo.com/");

	            // Step 4: Explicit wait (Selenium 4)
	            WebDriverWait wait = new WebDriverWait(driver, (10));

	            // Step 5: Locate username and password fields
	            WebElement username = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
	            WebElement password = driver.findElement(By.id("password"));

	            // Step 6: Enter credentials
	            username.sendKeys("standard_user");
	            password.sendKeys("secret_sauce");

	            // Step 7: Click login button
	            WebElement loginBtn = driver.findElement(By.id("login-button"));
	            loginBtn.click();

	            // Step 8: Verify login by checking URL contains "inventory"
	            wait.until(ExpectedConditions.urlContains("inventory"));
	            System.out.println("Login Successful!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            // Step 9: Close browser
	            driver.quit();
	        }
	    }
	}
	
