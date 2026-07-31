package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MtsOnlineRechargeTest extends BaseTest {

    @Test
    public void testBlockTitle() {
        String title = homePage.getBlockTitleText();
        System.out.println("=== ЗАГОЛОВОК: " + title + " ===");
        assertTrue(title.contains("ОНЛАЙН") || title.contains("Онлайн") || title.contains("ПОПОЛНЕНИЕ"),
                "Заголовок не содержит 'ОНЛАЙН ПОПОЛНЕНИЕ'");
    }

    @Test
    public void testPaymentLogosExist() {
        int logosCount = homePage.getPaymentLogosCount();
        System.out.println("=== ЛОГОТИПОВ НАЙДЕНО: " + logosCount + " ===");
        assertTrue(logosCount > 0, "Логотипы платёжных систем не найдены");
    }

    @Test
    public void testMoreDetailsLink() {
        homePage.clickMoreDetails();
        String currentUrl = homePage.getCurrentUrl();
        System.out.println("=== ТЕКУЩИЙ URL: " + currentUrl + " ===");
        assertTrue(currentUrl.contains("tariffs") || currentUrl.contains("service") || currentUrl.contains("detail"),
                "Ссылка 'Подробнее' не ведёт на нужную страницу");
    }

    @Test
    public void testContinueButtonForCommunicationService() {
        homePage.selectServicesTab();
        homePage.enterPhoneNumber("297777777");
        homePage.enterSum("10");

        assertTrue(homePage.isContinueButtonEnabled(), "Кнопка 'Продолжить' неактивна");

        homePage.clickContinue();

        // Ждём возможного изменения URL
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = homePage.getCurrentUrl();
        System.out.println("=== ТЕКУЩИЙ URL ПОСЛЕ КЛИКА: " + currentUrl + " ===");

        // Проверяем, что URL изменился
        boolean isUrlChanged = !currentUrl.equals("https://www.mts.by/");
        boolean isPaymentPage = currentUrl.contains("pay") || currentUrl.contains("order") || currentUrl.contains("payment");

        assertTrue(isUrlChanged || isPaymentPage,
                "Страница не изменилась после нажатия 'Продолжить'");
    }
}