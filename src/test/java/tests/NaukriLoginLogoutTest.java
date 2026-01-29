package tests;

import framework.base.BaseTest;
import framework.config.ConfigReader;
import framework.pages.NaukriLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NaukriLoginLogoutTest extends BaseTest {

    @Test(description = "Verify user can login and logout on Naukri")
    public void testLoginAndLogout() {
        extentTest.info("Starting login and logout test");
        
        NaukriLoginPage loginPage = new NaukriLoginPage(driver);
        extentTest.info("Created NaukriLoginPage instance");

        String username = ConfigReader.getUsername();
        String password = ConfigReader.getPassword();
        extentTest.info("Retrieved credentials from config");

        extentTest.info("Attempting to login with username: " + username);
        loginPage.login(username, password);
        extentTest.pass("Login successful");

        Assert.assertTrue(loginPage.isLoggedIn(), "User should be logged in.");
        extentTest.pass("Verified user is logged in");

        extentTest.info("Attempting to logout");
        loginPage.logout();
        extentTest.pass("Logout successful");

        Assert.assertTrue(loginPage.isLoggedOut(), "User should be logged out.");
        extentTest.pass("Verified user is logged out");
        
        extentTest.info("Test completed successfully");
    }
}

