package Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class RecruitementTest {

	    static WebDriver driver;

	    public static void main(String[] args) throws InterruptedException {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/");
	        Thread.sleep(2000);

	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        Thread.sleep(4000);
	        System.out.println("Login Successful ✅\n");
	        testRecruitment();
          
	    }

	    public static void clickAndVerify(String menuName) throws InterruptedException {
	        try {
	            Thread.sleep(2000);

	            driver.findElement(By.xpath("//span[normalize-space()='" + menuName + "']")).click();
	            Thread.sleep(3000);

	            boolean opened = driver.findElement(By.xpath("//h6")).isDisplayed();

	            if (opened) {
	                System.out.println("✅ PASS → " + menuName + " opened");
	            } else {
	                System.out.println("❌ FAIL → " + menuName);
	            }

	        } catch (Exception e) {
	            System.out.println("❌ FAIL → " + menuName + " | " + e.getMessage());
	        }
	    }

	    public static void testRecruitment() throws InterruptedException {
	        System.out.println("TC05 - Recruitment Page");
	        clickAndVerify("Recruitment");
	    }

}
