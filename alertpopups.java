package newChallange;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class alertpopups {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1️⃣ Normal Alert
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
        Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println(alert1.getText());
        alert1.accept();

        // 2️⃣ Confirmation Alert (OK)
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println(alert2.getText());
        alert2.accept(); // OK button

        // 3️⃣ Prompt Alert
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
        Alert alert3 = wait.until(ExpectedConditions.alertIsPresent());
        alert3.sendKeys("Welcome to you");
        alert3.accept();

        driver.quit();
    }
}
