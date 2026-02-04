package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TextBoxPage;

public class TextBoxTest extends BaseTest {

    @Test
    public void shouldSubmitValidData() {
        TextBoxPage page = new TextBoxPage(driver, wait);
        page.open();
        page.fillForm("Иван Петров", "ivan.petrov@example.com", "Москва", "Санкт-Петербург");

        Assert.assertTrue(page.isOutputVisible(),
                "После отправки формы должен появиться блок с результатами.");
    }

    @Test
    public void shouldHighlightInvalidEmail() {
        TextBoxPage page = new TextBoxPage(driver, wait);
        page.open();
        page.fillForm("Иван Петров", "неправильный-email", "Москва", "Санкт-Петербург");

        String cssClass = page.getEmailFieldClass();
        Assert.assertTrue(cssClass.contains("field-error") || cssClass.contains("error"),
                "Поле email должно подсветиться красным при невалидном значении.");
    }
}