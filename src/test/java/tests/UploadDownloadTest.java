package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UploadDownloadPage;

import java.io.File;
import java.nio.file.Files;

public class UploadDownloadTest extends BaseTest {

    @Test
    public void shouldUploadFileSuccessfully() {
        UploadDownloadPage page = new UploadDownloadPage(driver, wait);
        page.open();

        // ========= ОТЛАДОЧНАЯ ИНФОРМАЦИЯ =========
        System.out.println("=== НАЧАЛО ОТЛАДКИ ===");

        // 1. Проверяем текущую директорию
        File currentDir = new File(".");
        System.out.println("Текущая рабочая директория: " + currentDir.getAbsolutePath());

        // 2. Проверяем путь к нашему файлу
        File testFile = new File("test-files/test-upload.txt");
        System.out.println("Относительный путь к файлу: " + testFile.getPath());
        System.out.println("Абсолютный путь к файлу: " + testFile.getAbsolutePath());
        System.out.println("Файл существует? " + testFile.exists());

        // 3. Проверяем папку test-files
        File testFilesDir = new File("test-files");
        System.out.println("Папка test-files существует? " + testFilesDir.exists());
        if (testFilesDir.exists()) {
            System.out.println("Содержимое папки test-files:");
            File[] files = testFilesDir.listFiles();
            if (files != null) {
                for (File f : files) {
                    System.out.println("  - " + f.getName() + " (размер: " + f.length() + " байт)");
                }
            }
        }

        // 4. Если файла нет — создаём его
        if (!testFile.exists()) {
            System.out.println("Файл не найден, создаём...");
            try {
                testFile.getParentFile().mkdirs(); // Создаём папки если нет
                testFile.createNewFile();
                // Записываем текст в файл
                Files.write(testFile.toPath(), "Test file for DemoQA upload".getBytes());
                System.out.println("✅ Файл создан!");
                System.out.println("Теперь файл существует? " + testFile.exists());
            } catch (Exception e) {
                System.out.println("❌ Не удалось создать файл: " + e.getMessage());
                e.printStackTrace();
                return; // Прерываем тест
            }
        }

        System.out.println("=== КОНЕЦ ОТЛАДКИ ===");
        // ========================================

        // Загружаем файл
        String filePath = testFile.getAbsolutePath();
        System.out.println("🔄 Загружаем файл по пути: " + filePath);
        page.uploadFile(filePath);

        // Даём время на обработку
        try {
            System.out.println("⏳ Ждём 2 секунды...");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверяем результат
        String uploadedText = page.getUploadedFilePathText();
        System.out.println("📝 Текст после загрузки: '" + uploadedText + "'");

        // Проверяем что текст не пустой
        Assert.assertFalse(uploadedText.isEmpty(),
                "После загрузки должен появиться текст с путём файла. Текст: " + uploadedText);

        System.out.println("✅ Тест завершён успешно!");
    }
}