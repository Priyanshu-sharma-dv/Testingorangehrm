package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddAdmin {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 🌐 OPEN WEBSITE
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(2000);

        // 🔐 LOGIN
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(4000);
        System.out.println("Login Done ✅");

        // 📂 CLICK ADMIN MENU
        driver.findElement(By.xpath("//span[normalize-space()='Admin']")).click();
        Thread.sleep(3000);

        // ➕ CLICK ADD BUTTON
        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
        Thread.sleep(3000);

        System.out.println("Add User Page Opened ✅");

        // 🔽 USER ROLE DROPDOWN (1st dropdown)
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        // 🔽 STATUS DROPDOWN (2nd dropdown)
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

        // 👤 EMPLOYEE NAME
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("San");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@role='option'][1]")).click();

        // 🆔 USERNAME (UNIQUE)
        driver.findElement(By.xpath("//label[text()='Username']/following::input[1]"))
              .sendKeys("user" + System.currentTimeMillis());

        // 🔑 PASSWORD
        driver.findElement(By.xpath("//label[text()='Password']/following::input[1]"))
              .sendKeys("Test@1234");

        // 🔑 CONFIRM PASSWORD
        driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[1]"))
              .sendKeys("Test@1234");

        // 💾 CLICK SAVE
        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

        Thread.sleep(5000);
        System.out.println("Admin Added Successfully 🎉");

        // ❌ CLOSE BROWSER
        
    }
}