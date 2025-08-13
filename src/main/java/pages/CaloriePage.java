package pages;

//import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class CaloriePage {

    private WebDriver driver;

    // Locators
    private By ageFeild = By.id("cage");
    private By heightFeild = By.id("cheightmeter");
    private By weigthFeild = By.id("ckg");
    private By calculateButton = By.xpath("//tbody/tr/td[2]/input[3]");
    private By clearButton = By.id("cheightmeter");

    public CaloriePage(WebDriver driver) {
        this.driver = driver;
    }

    // Methods
    public void enterAge(String age) {
        WebElement ageInput = driver.findElement(ageFeild);
        ageInput.clear();
        ageInput.sendKeys(String.valueOf(age));
    }

    public void enterHeight(String height) {
        WebElement heightInput = driver.findElement(heightFeild);
        heightInput.clear();
        heightInput.sendKeys(String.valueOf(height));
    }

    public void enterWeight(String weight) {
        WebElement weightInput = driver.findElement(weigthFeild);
        weightInput.clear();
        weightInput.sendKeys(String.valueOf(weight));
    }

    public void clickCalculateButton() {
        WebElement calculate = driver.findElement(calculateButton);
        calculate.click();
    }
    public void clickClearButton() {
        WebElement clear = driver.findElement(clearButton);
        clear.click();
    }

    public void calculate(String age , String height, String weight) {
        enterHeight(height);
        enterWeight(weight);
        enterAge(age);
    }
    public void checkFeildsAreEmpty(){
        clickCalculateButton();
        driver.findElement(By.xpath("//body/div[@id='contentout']/div[@id='content']/div[3]")).isDisplayed();
    }


}
