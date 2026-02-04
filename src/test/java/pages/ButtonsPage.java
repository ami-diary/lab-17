package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ButtonsPage extends BasePage {

    // Локаторы кнопок (проверь на сайте!)
    private final By doubleClickBtn = By.id("doubleClickBtn");
    private final By rightClickBtn = By.id("rightClickBtn");
    private final By clickMeBtn = By.xpath("//button[text()='Click Me']");

    // Локаторы сообщений
    private final By doubleClickMessage = By.id("doubleClickMessage");
    private final By rightClickMessage = By.id("rightClickMessage");
    private final By dynamicClickMessage = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/buttons");
        // Ждём появления заголовка
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[text()='Buttons']")
        ));
        System.out.println("Страница Buttons загружена");
    }

    // Двойной клик
    public void doubleClickButton() {
        System.out.println("Пытаемся найти кнопку doubleClickBtn...");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(doubleClickBtn));
        System.out.println("Кнопка найдена, делаем двойной клик...");
        new Actions(driver).doubleClick(button).perform();
        System.out.println("Двойной клик выполнен");
    }

    // Правый клик
    public void rightClickButton() {
        System.out.println("Пытаемся найти кнопку rightClickBtn...");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(rightClickBtn));
        System.out.println("Кнопка найдена, делаем правый клик...");
        new Actions(driver).contextClick(button).perform();
        System.out.println("Правый клик выполнен");
    }

    // Обычный клик
    public void simpleClickButton() {
        System.out.println("Пытаемся найти кнопку 'Click Me'...");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(clickMeBtn));
        System.out.println("Кнопка найдена, кликаем...");
        button.click();
        System.out.println("Клик выполнен");
    }

    // Проверки сообщений
    public boolean isDoubleClickMessageVisible() {
        System.out.println("Проверяем сообщение doubleClickMessage...");
        return el(doubleClickMessage).isDisplayed();
    }

    public boolean isRightClickMessageVisible() {
        System.out.println("Проверяем сообщение rightClickMessage...");
        return el(rightClickMessage).isDisplayed();
    }

    public boolean isDynamicClickMessageVisible() {
        System.out.println("Проверяем сообщение dynamicClickMessage...");
        return el(dynamicClickMessage).isDisplayed();
    }
}