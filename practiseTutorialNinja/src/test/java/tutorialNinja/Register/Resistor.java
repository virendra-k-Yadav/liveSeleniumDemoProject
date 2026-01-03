package tutorialNinja.Register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Date;

public class Resistor {
    @Test
    public  void registerWithManadats() {
        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://tutorialsninja.com/demo/");
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.id("input-firstname")).sendKeys("John");
        driver.findElement(By.id("input-lastname")).sendKeys("Doe");
            driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
            driver.findElement(By.id("input-telephone")).sendKeys("6372927322");
            driver.findElement(By.id("input-password")).sendKeys("12345");
            driver.findElement(By.id("input-confirm")).sendKeys("12345");
            driver.findElement(By.name("agree")).click();
            driver.findElement(By.xpath("//input[@value='Continue']")).click();
        Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
        String expectedRes="Your Account Has Been Created!";
        Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Your Account Has Been Created!']")).getText(),expectedRes);
       // AssertAll();
        driver.findElement(By.xpath("//a[text()='Continue']")).click();
        Assert.assertFalse(driver.findElement(By.partialLinkText("dit your")).isDisplayed());
driver.quit();
    }
    public  String generateNewEmail(){
       // Date date = new Date();
       // String dateString = new Date().toString();
       // String  noSpaceDateString = new Date().toString().replace("\\s", "");
        String noSpaceAndColon= new Date().toString().replaceAll("\\s", "").replaceAll("\\:","");
        String email= noSpaceAndColon+"@gmail.com";
        return email;

    }
}
