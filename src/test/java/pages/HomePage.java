package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    WebDriver driver;

    By fromCity = By.name("fromPort");
    By toCity = By.name("toPort");
    By findFlights = By.xpath("//input[@value='Find Flights']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    public void selectCities() {

        Select from = new Select(driver.findElement(By.name("fromPort")));
        from.selectByVisibleText("Boston");

        Select to = new Select(driver.findElement(By.name("toPort")));
        to.selectByVisibleText("London");

        driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
    }

    public void selectCities(String fromCityName, String toCityName) {

        Select from = new Select(driver.findElement(By.name("fromPort")));
        from.selectByVisibleText(fromCityName);

        Select to = new Select(driver.findElement(By.name("toPort")));
        to.selectByVisibleText(toCityName);

        driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
    }
}