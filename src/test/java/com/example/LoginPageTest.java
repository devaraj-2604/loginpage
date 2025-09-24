import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.LoginPage;

public class LoginPageTest {
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        loginPage = new LoginPage();
    }

    @Test
    public void testValidateCredentials_ValidCredentials_ReturnsTrue() {
        boolean result = loginPage.validateCredentials("validUser", "validPassword");
        Assertions.assertTrue(result);
    }

    @Test
    public void testValidateCredentials_InvalidCredentials_ReturnsFalse() {
        boolean result = loginPage.validateCredentials("invalidUser", "invalidPassword");
        Assertions.assertFalse(result);
    }

    @Test
    public void testDisplayLoginPage() {
        String result = loginPage.displayLoginPage();
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Login Page", result); // Assuming the login page returns this string
    }
}