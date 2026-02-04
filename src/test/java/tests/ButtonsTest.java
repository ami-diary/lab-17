package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ButtonsPage;

public class ButtonsTest extends BaseTest {

    @Test
    public void shouldShowMessageAfterDoubleClick() {
        ButtonsPage page = new ButtonsPage(driver, wait);
        page.open();
        page.doubleClickButton();

        Assert.assertTrue(page.isDoubleClickMessageVisible(),
                "После двойного клика должно появиться сообщение");
    }

    @Test
    public void shouldShowMessageAfterRightClick() {
        ButtonsPage page = new ButtonsPage(driver, wait);
        page.open();
        page.rightClickButton();

        Assert.assertTrue(page.isRightClickMessageVisible(),
                "После правого клика должно появиться сообщение");
    }

    @Test
    public void shouldShowMessageAfterSimpleClick() {
        ButtonsPage page = new ButtonsPage(driver, wait);
        page.open();
        page.simpleClickButton();

        Assert.assertTrue(page.isDynamicClickMessageVisible(),
                "После обычного клика должно появиться сообщение");
    }
}