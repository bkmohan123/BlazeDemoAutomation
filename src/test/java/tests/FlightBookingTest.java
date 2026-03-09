package tests;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;

import base.BaseTest;
import pages.HomePage;
import pages.FlightPage;
import pages.PurchasePage;
import listeners.TestListener;
import utils.ExcelUtil;

@Listeners(TestListener.class)

public class FlightBookingTest extends BaseTest {

    // Excel DataProvider
    @DataProvider(name = "flightData")
    public Object[][] getData() {

        String path = System.getProperty("user.dir") + "/testdata/city_routes.xlsx";
        return ExcelUtil.getTestData(path, "Sheet1");

    }

    // -----------------------------
    // 1. Verify Homepage
    // -----------------------------
    @Test
    public void verifyHomePage() {

        String title = driver.getTitle();
        System.out.println("Homepage Title: " + title);

        assert title.contains("BlazeDemo");

    }

    // -----------------------------
    // 2. Verify City Selection
    // -----------------------------
    @Test
    public void verifyCitySelection() {

        HomePage home = new HomePage(driver);
        home.selectCities();

    }

    // -----------------------------
    // 3. Verify Flights List
    // -----------------------------
    @Test
    public void verifyFlightsList() {

        HomePage home = new HomePage(driver);
        home.selectCities();

        boolean flightsDisplayed = driver.getPageSource().contains("Flights from");
        System.out.println("Flights displayed: " + flightsDisplayed);

        assert flightsDisplayed;

    }

    // -----------------------------
    // 4. Verify Flight Selection
    // -----------------------------
    @Test
    public void verifyFlightSelection() {

        HomePage home = new HomePage(driver);
        home.selectCities();

        FlightPage flight = new FlightPage(driver);
        flight.chooseFlight();

    }

    // -----------------------------
    // 5. Verify Booking Form
    // -----------------------------
    @Test
    public void verifyBookingForm() {

        HomePage home = new HomePage(driver);
        home.selectCities();

        FlightPage flight = new FlightPage(driver);
        flight.chooseFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.bookFlight();

    }

    // -----------------------------
    // 6. Verify Booking Confirmation
    // -----------------------------
    @Test
    public void verifyBookingConfirmation() {

        HomePage home = new HomePage(driver);
        home.selectCities();

        FlightPage flight = new FlightPage(driver);
        flight.chooseFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.bookFlight();

        boolean success = driver.getPageSource().contains("Thank you for your purchase");

        System.out.println("Booking successful: " + success);

        assert success;

    }

    // -----------------------------
    // 7. Excel Data Driven Booking
    // -----------------------------
    @Test(dataProvider = "flightData")
    public void bookFlight(String fromCity, String toCity) {

        System.out.println("Running test for route: " + fromCity + " → " + toCity);

        HomePage home = new HomePage(driver);
        home.selectCities(fromCity, toCity);

        FlightPage flight = new FlightPage(driver);
        flight.chooseFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.bookFlight();

        boolean success = driver.getPageSource().contains("Thank you for your purchase");

        System.out.println("Booking successful: " + success);

        assert success;

    }

}