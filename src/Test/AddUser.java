package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddUser {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

       
        driver.get("https://opensource-demo.orangehrmlive.com/");

        Thread.sleep(2000);

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(3000);

        System.out.println("Login Done ✅");

        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        Thread.sleep(2000);


        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

        Thread.sleep(2000);

        System.out.println("Add User Page Opened ✅");

       
        driver.findElement(By.xpath("//label[text()='User Role']/following::div[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[text()='ESS']")).click();

        
        driver.findElement(By.xpath("//label[text()='Status']/following::div[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

  
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Sanjay");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@role='option'][1]")).click();

        driver.findElement(By.xpath("//label[text()='Username']/following::input[1]"))
              .sendKeys("Sanjay123");

  
        driver.findElement(By.xpath("//label[text()='Password']/following::input[1]"))
              .sendKeys("Test@1234");

       
        driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[1]"))
              .sendKeys("Test@1234");

 
        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

        Thread.sleep(3000);

        System.out.println("User Added Successfully 🎉");

        
    }
}