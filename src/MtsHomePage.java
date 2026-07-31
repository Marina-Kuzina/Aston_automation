package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MtsHomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ===== ЛОКАТОРЫ =====
    private final By blockTitle = By.xpath("//h2[contains(translate(text(), 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ', 'абвгдеёжзийклмнопрстуфхцчшщъыьэюя'), 'онлайн пополнение')]");
    private final By paymentLogos = By.xpath("//div[contains(@class, 'pay')]//img | //div[contains(@class, 'payment')]//img");
    private final By moreDetailsLink = By.xpath("//a[contains(@href, 'tariffs') or contains(@href, 'service')]");
    private final By servicesTab = By.xpath("//span[contains(text(), 'Услуги связи')] | //div[contains(text(), 'Услуги связи')]");
    private final By phoneInput = By.xpath("//input[contains(@placeholder, 'телефон') or contains(@placeholder, 'Телефон') or contains(@name, 'phone')]");
    private final By sumInput = By.xpath("//input[contains(@placeholder, 'Сумма') or contains(@placeholder, 'сумма') or contains(@name, 'sum')]");
    private final By continueButton = By.xpath("//button[contains(text(), 'Продолжить') or contains(text(), 'Оплатить')]");

    // ===== КУКИ =====
    private final By cookieBanner = By.xpath("//div[contains(@class, 'cookie')]");
    private final By cookieAcceptButton = By.xpath("//button[contains(text(), 'Принять')]");

    public MtsHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void acceptCookies() {
        try {
            WebElement banner = wait.until(ExpectedConditions.visibilityOfElementLocated(cookieBanner));
            if (banner.isDisplayed()) {
                WebElement acceptBtn = wait.until(ExpectedConditions.elementToBeClickable(cookieAcceptButton));
                acceptBtn.click();
                wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
            }
        } catch (Exception e) {
            System.out.println("Куки-баннер не найден или уже закрыт");
        }
    }

    public void waitForPageLoad() {
        wait.until(driver -> ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }

    public String getBlockTitleText() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(blockTitle)).getText();
        } catch (Exception e) {
            // Если не нашли по xpath, ищем по тегу h2 и выводим весь текст
            List<WebElement> headers = driver.findElements(By.xpath("//h2"));
            for (WebElement h : headers) {
                String text = h.getText();
                if (text.contains("ОНЛАЙН") || text.contains("Онлайн")) {
                    return text;
                }
            }
            return "Заголовок не найден";
        }
    }

    public int getPaymentLogosCount() {
        try {
            List<WebElement> logos = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(paymentLogos));
            return logos.size();
        } catch (Exception e) {
            // Если не нашли, ищем все img в блоке оплаты
            List<WebElement> images = driver.findElements(By.xpath("//div[contains(@class, 'pay')]//img"));
            return images.size();
        }
    }

    public void clickMoreDetails() {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(moreDetailsLink));
            element.click();
        } catch (Exception e) {
            // Альтернативный поиск
            WebElement element = driver.findElement(By.xpath("//a[contains(text(), 'Подробнее')]"));
            element.click();
        }
    }

    public void selectServicesTab() {
        try {
            WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(servicesTab));
            tab.click();
        } catch (Exception e) {
            // Альтернативный поиск
            WebElement tab = driver.findElement(By.xpath("//div[contains(text(), 'Услуги')]"));
            tab.click();
        }
    }

    public void enterPhoneNumber(String phone) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput));
        input.clear();
        input.sendKeys(phone);
    }

    public void enterSum(String sum) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(sumInput));
        input.clear();
        input.sendKeys(sum);
    }

    public void clickContinue() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        button.click();
    }

    public boolean isContinueButtonEnabled() {
        try {
            return driver.findElement(continueButton).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}