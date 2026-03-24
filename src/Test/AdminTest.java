package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class AdminTest {

    public static void main(String[] args) {

        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();

        dr.get("https://opensource-demo.orangehrmlive.com/");

        WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(15));

    
        WebElement username = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );

        username.sendKeys("Admin");

        
        dr.findElement(By.name("password")).sendKeys("admin123");

        dr.findElement(By.xpath("//button[@type='submit']")).click();

       
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
            )
        );

        System.out.println("Login Successful ✅");


        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Admin']")
            )
        ).click();

       
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='User Management']")
            )
        );

        System.out.println("Admin Page Opened ✅");

       
    }
}