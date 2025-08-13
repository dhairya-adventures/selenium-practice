package com.qa.mystepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pages.CaloriePage;
import org.openqa.selenium.WebElement;


public class CalculateCaloriesDefinitions {

    private WebDriver driver;
    private CaloriePage caloriePage;

    @Before
    public void setup(){
        driver = new ChromeDriver();
    }

    @After
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

    @Given("I am on the Calorie Calculator website")
    public void i_am_on_the_calorie_calculator_website() {
        driver.get("https://www.calculator.net/carbohydrate-calculator.html");
        caloriePage = new CaloriePage(driver);
    }

    @Given("I have entered valid age weight and height")
    public void i_have_entered_valid_age_weight_and_height() {
        caloriePage.enterAge("30");
        caloriePage.enterHeight("170");
        caloriePage.enterWeight("67");
        caloriePage.calculate("30", "170", "67");
    }

    @Given("I have entered invalid {string} {string} and {string}")
    public void i_have_entered_invalid_and(String string, String string2, String string3) {
        caloriePage.calculate(string, string2, string3);
    }

    @When("I click on the Calculate button")
    public void i_click_on_the_calculate_button() {
        caloriePage.clickCalculateButton();
    }

    @Then("I should be shown the result page with the calculated calorie counts")
    public void i_should_see_calculated_results() {
        // check if redirects to results page by validating the result locator
        Assert.assertEquals( driver.findElement(By.cssSelector(".h2result")).isDisplayed(), true);
    }

    @Then("I should see the error message {string}")
    public void i_should_see_an_error_message(String errorMessage) {
       // introducing wait to enable recognition of locator
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//font[@color='red']")
        ));
        Assert.assertTrue(errorMsg.isDisplayed());
    }

    @When("I click on the Clear button")
    public void i_click_on_clear_button() {
        caloriePage.clickClearButton();
    }

    @Then("All the fields in the calculator should be cleared")
    public void all_the_fields_in_the_calculator_should_be_cleared() {
        // Assert that the fields are cleared
        caloriePage.checkFeildsAreEmpty();
    }
}

