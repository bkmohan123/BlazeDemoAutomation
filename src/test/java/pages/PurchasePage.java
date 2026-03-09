package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void bookFlight() {

        driver.findElement(By.id("inputName")).sendKeys("Mohan");
        driver.findElement(By.id("address")).sendKeys("Bangalore");
        driver.findElement(By.id("city")).sendKeys("Bangalore");

        driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
    }
}