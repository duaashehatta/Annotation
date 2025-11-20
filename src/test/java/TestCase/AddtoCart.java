package TestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class AddtoCart {

    WebDriver driver;
    String URL = "https://www.automationexercise.com/";
    SoftAssert soft;


    @BeforeMethod
    public void PreCondition(){
        System.out.println("Open Browser");
        ChromeOptions option = new ChromeOptions();
        option.addArguments("--incognito");
        driver = new ChromeDriver(option);
        driver.manage().window().maximize();
        driver.get(URL);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        soft = new SoftAssert();

    }

    @Test
    public void ValidCart(){
        System.out.println("Testing Cart");
        Assert.assertEquals(driver.getCurrentUrl(),URL);
        WebElement product = driver.findElement(By.xpath("//a[@data-product-id='1']"));
        product.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String AddtoCartText = driver.findElement(By.xpath("//div[@class='modal-body']/p")).getText();
        Assert.assertEquals(AddtoCartText,"Your product has been added to cart.");
        WebElement continueShpingBtn = driver.findElement(By.xpath("//button[text()='Continue Shopping']"));
        String colour = continueShpingBtn.getCssValue("background-color");
        System.out.println(colour);
        String HexCode = Color.fromString(colour).asHex();
        System.out.println(HexCode);
        soft.assertEquals(HexCode,"#00ff00");

    }

    @AfterMethod
    public void Final(){
        System.out.println("Close Browser");
        driver.quit();

    }
}
