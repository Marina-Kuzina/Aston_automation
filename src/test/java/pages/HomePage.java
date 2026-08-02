package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {

    // ===== ВКЛАДКИ =====
    @FindBy(xpath = "//span[contains(text(), 'Услуги связи')]")
    private WebElement servicesTab;

    @FindBy(xpath = "//span[contains(text(), 'Домашний интернет')]")
    private WebElement homeInternetTab;

    @FindBy(xpath = "//span[contains(text(), 'Рассрочка')]")
    private WebElement installmentTab;

    @FindBy(xpath = "//span[contains(text(), 'Задолженность')]")
    private WebElement debtTab;

    // ===== ПОЛЯ ВВОДА =====
    @FindBy(xpath = "//input[contains(@placeholder, 'Номер телефона') or contains(@placeholder, 'телефон')]")
    private WebElement phoneInput;

    @FindBy(xpath = "//input[contains(@placeholder, 'Сумма')]")
    private WebElement sumInput;

    @FindBy(xpath = "//input[contains(@placeholder, 'Счет')]")
    private WebElement accountInput;

    @FindBy(xpath = "//input[contains(@placeholder, 'Номер договора')]")
    private WebElement contractInput;

    @FindBy(xpath = "//input[contains(@placeholder, 'E-mail')]")
    private WebElement emailInput;

    @FindBy(xpath = "//button[contains(text(), 'ПРОДОЛЖИТЬ') or contains(text(), 'Продолжить')]")
    private WebElement continueButton;

    // ===== КУКИ =====
    @FindBy(xpath = "//div[contains(@class, 'cookie')]//button[contains(text(), 'Принять')]")
    private WebElement cookieAcceptButton;

    // ===== МОДАЛЬНОЕ ОКНО (гибкие локаторы) =====
    private final By modalLocator = By.xpath("//div[contains(@class, 'modal') or contains(@class, 'popup') or contains(@class, 'overlay') or contains(@class, 'payment') or contains(@class, 'dialog')]");

    private final By modalSumLocator = By.xpath("//div[contains(@class, 'modal')]//*[contains(text(), '10')] | //div[contains(@class, 'popup')]//*[contains(text(), '10')]");

    private final By modalPayButtonLocator = By.xpath("//button[contains(text(), 'Оплатить') or contains(text(), 'Оплата')]");

    private final By modalPhoneLocator = By.xpath("//*[contains(text(), '297777777') or contains(text(), '297 777 777')]");

    private final By cardNumberInputLocator = By.xpath("//input[contains(@placeholder, 'Номер карты') or contains(@placeholder, 'card')]");
    private final By cardExpiryInputLocator = By.xpath("//input[contains(@placeholder, 'MM/ГГ') or contains(@placeholder, 'месяц') or contains(@placeholder, 'MM/YY')]");
    private final By cardCvvInputLocator = By.xpath("//input[contains(@placeholder, 'CVV') or contains(@placeholder, 'CVC')]");

    private final By paymentIconsLocator = By.xpath("//div[contains(@class, 'modal')]//img | //div[contains(@class, 'popup')]//img");

    // ===== КОНСТРУКТОР =====
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ===== МЕТОДЫ ДЛЯ КУКИ =====
    public void acceptCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cookieAcceptButton)).click();
        } catch (Exception ignored) {}
    }

    // ===== ВЫБОР ВКЛАДОК =====
    public void selectServicesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(servicesTab)).click();
    }

    public void selectHomeInternetTab() {
        wait.until(ExpectedConditions.elementToBeClickable(homeInternetTab)).click();
    }

    public void selectInstallmentTab() {
        wait.until(ExpectedConditions.elementToBeClickable(installmentTab)).click();
    }

    public void selectDebtTab() {
        wait.until(ExpectedConditions.elementToBeClickable(debtTab)).click();
    }

    // ===== ЗАПОЛНЕНИЕ ПОЛЕЙ =====
    public void enterPhone(String phone) {
        wait.until(ExpectedConditions.visibilityOf(phoneInput)).clear();
        phoneInput.sendKeys(phone);
    }

    public void enterSum(String sum) {wait.until(ExpectedConditions.visibilityOf(sumInput)).clear();
        sumInput.sendKeys(sum);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public boolean isContinueButtonEnabled() {
        return continueButton.isEnabled();
    }

    // ===== ПЛЕЙСХОЛДЕРЫ =====
    public String getPhonePlaceholder() {
        return phoneInput.getAttribute("placeholder");
    }

    public String getSumPlaceholder() {
        return sumInput.getAttribute("placeholder");
    }

    public String getAccountPlaceholder() {
        return accountInput.getAttribute("placeholder");
    }

    public String getContractPlaceholder() {
        return contractInput.getAttribute("placeholder");
    }

    public String getEmailPlaceholder() {
        return emailInput.getAttribute("placeholder");
    }

    // ===== ЗАГОЛОВОК =====
    public String getBlockTitle() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[contains(text(), 'ОНЛАЙН') or contains(text(), 'ПОПОЛНЕНИЕ')]")
            )).getText();
        } catch (Exception e) {
            return "Заголовок не найден";
        }
    }

    // ===== ЛОГОТИПЫ =====
    public int getPaymentLogosCount() {
        try {
            return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class, 'pay')]//img")
            )).size();
        } catch (Exception e) {
            return 0;
        }
    }

    // ===== ССЫЛКА "ПОДРОБНЕЕ" =====
    public void clickMoreDetails() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(@href, 'tariffs') or contains(text(), 'Подробнее')]")
            )).click();
        } catch (Exception e) {
            System.out.println("Ссылка 'Подробнее' не найдена");
        }
    }

    // ===== ТЕКУЩИЙ URL =====
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // ===== МОДАЛЬНОЕ ОКНО =====
    public boolean isPaymentModalVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(modalLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getModalSum() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(modalSumLocator)).getText();
        } catch (Exception e) {
            return "Сумма не найдена";
        }
    }

    public String getModalPayButtonText() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(modalPayButtonLocator)).getText();
        } catch (Exception e) {
            return "Кнопка не найдена";
        }
    }

    public String getModalPhone() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(modalPhoneLocator)).getText();
        } catch (Exception e) {
            return "Телефон не найден";
        }
    }

    public String getCardNumberPlaceholder() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumberInputLocator)).getAttribute("placeholder");
        } catch (Exception e) {
            return "Placeholder не найден";
        }
    }

    public String getCardExpiryPlaceholder() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cardExpiryInputLocator)).getAttribute("placeholder");
        } catch (Exception e) {
            return "Placeholder не найден";
        }
    }

    public String getCardCvvPlaceholder() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cardCvvInputLocator)).getAttribute("placeholder");
        } catch (Exception e) {
            return "Placeholder не найден";
        }
    }

    public int getPaymentIconsCount() {try {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(paymentIconsLocator)).size();
    } catch (Exception e) {
        return 0;
    }
    }
}