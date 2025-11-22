package cz.czechitas.automation.assertion;

import cz.czechitas.automation.ElementFinder;
import org.openqa.selenium.WebDriver;

import javax.annotation.ParametersAreNonnullByDefault;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Assertion facade for user-friendly assertions
 *
 * @author Jiri Koudelka
 * @since 1.0.0
 */
@ParametersAreNonnullByDefault
public final class AssertionFacade {

    private final ElementFinder elementFinder;
    public final ApplicationAssertion applicationSection;
    public final ApplicationDetailAssertion applicationDetailAction;

    public AssertionFacade(WebDriver webDriver)
    {
        this.elementFinder = new ElementFinder(webDriver);
        this.applicationSection = new ApplicationAssertion(elementFinder);
        this.applicationDetailAction = new ApplicationDetailAssertion(elementFinder);
    }

    public void checkPageUrl(String url) {
        var urlElement = elementFinder.findByXPath("//a[text()='www.czechitas.cz']");
        assertThat(urlElement.getText()).isEqualTo(url);
    }

    public void checkIsLoggedIn() {
        var loggedInText = elementFinder.findByCssSelector(".navbar-right span");
        assertThat(loggedInText.getText()).isEqualTo("Přihlášen");
    }

    public void CheckCreateAccountPresense() {
        var programmingText = elementFinder.findByXPath("//*[@id=\"create-account_form\"]");
        assertThat(programmingText.getText().trim()).isEqualTo("CREATE AN ACCOUNT\n" +
                "Please enter your email address to create an account.\n" +
                "Email address\n" +
                "Create an account");
    }

    public void checkRegistrationButtonPresense() {
        var registerButton = elementFinder.findByCssSelector(".btn-secondary");
        assertThat(registerButton.getText().trim()).isEqualTo("Zaregistrujte se");
    }

    public void checkLoginButtonPresense() {
        var registerButton = elementFinder.findByXPath("//*[@id=\"SubmitLogin\"]");
        assertThat(registerButton.getText().trim()).isEqualTo("Sign in");
    }

    public void checkForgottenPasswordPresense() {
        var registerButton = elementFinder.findByXPath("/html/body/div/div[2]/div/div[2]/div/div/div[2]/form/div/p[1]/a");
        assertThat(registerButton.getText().trim()).isEqualTo("Forgot your password?");
    }
}
