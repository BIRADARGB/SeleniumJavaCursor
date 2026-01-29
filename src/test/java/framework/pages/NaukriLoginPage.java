package framework.pages;

import framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NaukriLoginPage extends BasePage {

    private final WebDriverWait wait;

    // Locators may need adjustment if Naukri layout changes.

    @FindBy(id = "login_Layer")
    private WebElement loginLayerButton;

    @FindBy(xpath = "//input[@placeholder='Enter your active Email ID / Username' or @id='usernameField']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@type='password' and (contains(@placeholder,'password') or @id='passwordField')]")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[contains(@class,'loginButton') or contains(.,'Login')]")
    private WebElement loginButton;

    private final By profileMenu = By.xpath("//div[contains(@class,'user-name') or contains(@class,'nI-gNb-drawer__userName')]");
    private final By logoutLink = By.xpath("//a[contains(.,'Logout') or contains(.,'Log Out')]");

    public NaukriLoginPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openLoginPopupIfNeeded() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginLayerButton));
            loginLayerButton.click();
        } catch (Exception ignored) {
            // Login popup/button might already be visible or auto-opened.
        }
    }

    public void login(String username, String password) {
        openLoginPopupIfNeeded();

        wait.until(ExpectedConditions.visibilityOf(emailInput));
        emailInput.clear();
        emailInput.sendKeys(username);

        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public boolean isLoggedIn() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(profileMenu));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        WebElement profile = wait.until(ExpectedConditions.elementToBeClickable(profileMenu));
        profile.click();
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logout.click();
    }

    public boolean isLoggedOut() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login_Layer")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

