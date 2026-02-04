package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseTest {

    // Переменные, доступные во всех тестах-наследниках
    protected WebDriver driver;      // Драйвер для управления браузером
    protected WebDriverWait wait;    // Ожидания для элементов

    // Этот метод выполняется ПЕРЕД КАЖДЫМ тестом (@Test)
    @BeforeMethod
    public void setUp() {
        // 1. Автоматически скачиваем и настраиваем драйвер Chrome
        WebDriverManager.chromedriver().setup();

        // 2. Создаём экземпляр браузера Chrome
        driver = new ChromeDriver();

        // 3. Разворачиваем окно браузера на весь экран
        driver.manage().window().maximize();

        // 4. Создаём объект для явных ожиданий (20 секунд максимум)
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("Браузер запущен и готов к тестированию!");
    }

    // Этот метод выполняется ПОСЛЕ КАЖДОГО теста (@Test)
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Если драйвер существует
        if (driver != null) {
            // Закрываем браузер и освобождаем ресурсы
            driver.quit();
            System.out.println("Браузер закрыт.");
        }
    }
}