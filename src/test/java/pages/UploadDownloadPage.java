package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UploadDownloadPage extends BasePage {

    // Локаторы
    private final By uploadButton = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");
    private final By downloadButton = By.id("downloadButton");

    public UploadDownloadPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/upload-download");
        // Ждём заголовок
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[text()='Upload and Download']")
        ));
        System.out.println("✅ Страница Upload and Download загружена");
    }

    // Загружаем файл
    public void uploadFile(String filePath) {
        System.out.println("📤 Загружаем файл: " + filePath);
        // sendKeys отправляет путь к файлу в input типа file
        driver.findElement(uploadButton).sendKeys(filePath);
        System.out.println("✅ Файл загружен");
    }

    // Получаем текст с путём загруженного файла
    public String getUploadedFilePathText() {
        return el(uploadedFilePath).getText();
    }

    // Нажимаем кнопку Download (опционально)
    public void clickDownloadButton() {
        click(downloadButton);
        System.out.println("✅ Кнопка Download нажата");
    }
}