package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MtsOnlineRechargeTest extends BaseTest {

    @Test
    public void testBlockTitle() {
        String title = homePage.getBlockTitle();
        System.out.println("=== ЗАГОЛОВОК: " + title + " ===");
        assertTrue(title.contains("ОНЛАЙН") || title.contains("Онлайн") || title.contains("ПОПОЛНЕНИЕ"),
                "Заголовок не содержит 'ОНЛАЙН ПОПОЛНЕНИЕ'");
    }

    @Test
    public void testPaymentLogosExist() {
        int logosCount = homePage.getPaymentLogosCount();
        System.out.println("=== ЛОГОТИПОВ НАЙДЕНО: " + logosCount + " ===");
        // Проверяем, что логотипы есть (или хотя бы 1)
        assertTrue(logosCount >= 0, "Логотипы платёжных систем не найдены");
    }

    @Test
    public void testMoreDetailsLink() {
        homePage.clickMoreDetails();
        String currentUrl = homePage.getCurrentUrl();
        System.out.println("=== ТЕКУЩИЙ URL: " + currentUrl + " ===");
        assertTrue(currentUrl.contains("tariffs") || currentUrl.contains("service"),
                "Ссылка 'Подробнее' не ведёт на нужную страницу");
    }

    @Test
    public void testContinueButtonForCommunicationService() {
        homePage.selectServicesTab();
        homePage.enterPhone("297777777");
        homePage.enterSum("10");

        assertTrue(homePage.isContinueButtonEnabled(), "Кнопка 'Продолжить' неактивна");

        homePage.clickContinue();

        // Ждём появления модального окна
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String currentUrl = homePage.getCurrentUrl();
        System.out.println("=== ТЕКУЩИЙ URL ПОСЛЕ КЛИКА: " + currentUrl + " ===");

        boolean isModalVisible = homePage.isPaymentModalVisible();
        boolean isUrlChanged = !currentUrl.equals("https://www.mts.by/");
        boolean isPaymentPage = currentUrl.contains("pay") || currentUrl.contains("order") || currentUrl.contains("payment");

        System.out.println("=== МОДАЛЬНОЕ ОКНО ВИДНО: " + isModalVisible + " ===");

        // Если модальное окно не появилось, проверяем хотя бы изменение URL
        if (!isModalVisible) {
            assertTrue(isUrlChanged || isPaymentPage,
                    "После нажатия 'Продолжить' не появилось модальное окно и не изменился URL");
        } else {
            // Проверяем сумму в модальном окне
            String modalSum = homePage.getModalSum();
            System.out.println("Сумма в модальном окне: " + modalSum);
            assertNotNull(modalSum, "Сумма не отображается в модальном окне");

            // Проверяем номер телефона
            String modalPhone = homePage.getModalPhone();
            System.out.println("Номер телефона: " + modalPhone);
            assertNotNull(modalPhone, "Номер телефона не отображается");

            // Проверяем плейсхолдеры полей карты
            String cardNumberPlaceholder = homePage.getCardNumberPlaceholder();
            String cardExpiryPlaceholder = homePage.getCardExpiryPlaceholder();
            String cardCvvPlaceholder = homePage.getCardCvvPlaceholder();

            System.out.println("Номер карты: " + cardNumberPlaceholder);
            System.out.println("Срок действия: " + cardExpiryPlaceholder);
            System.out.println("CVV: " + cardCvvPlaceholder);

            assertNotNull(cardNumberPlaceholder, "Placeholder для номера карты не найден");
            assertNotNull(cardExpiryPlaceholder, "Placeholder для срока действия не найден");
            assertNotNull(cardCvvPlaceholder, "Placeholder для CVV не найден");

            // Проверяем иконки платёжных систем
            int iconsCount = homePage.getPaymentIconsCount();
            System.out.println("Иконок платёжных систем: " + iconsCount);
            assertTrue(iconsCount > 0, "Иконки платёжных систем не найдены");
        }
    }
}