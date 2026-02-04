package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextBoxPage extends BasePage {

    private final By userName = By.id("userName");
    private final By userEmail = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By outputBox = By.id("output");

    public TextBoxPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
        // Ждём появления заголовка страницы
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[text()='Text Box']")
        ));
    }

    public void fillForm(String name, String email, String currAddr, String permAddr) {
        // Заполняем поля
        el(userName).sendKeys(name);
        el(userEmail).sendKeys(email);
        el(currentAddress).sendKeys(currAddr);
        el(permanentAddress).sendKeys(permAddr);

        // Прокручиваем к кнопке
        scrollToElement(submitButton);
        // Кликаем
        click(submitButton);
    }

    public boolean isOutputVisible() {
        return el(outputBox).isDisplayed();
    }

    public String getEmailFieldClass() {
        return driver.findElement(userEmail).getAttribute("class");
    }
}