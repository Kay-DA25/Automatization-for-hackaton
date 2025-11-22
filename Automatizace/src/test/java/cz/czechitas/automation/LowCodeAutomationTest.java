package cz.czechitas.automation;

import org.junit.jupiter.api.Test;

/**
 * Test class for custom student tests
 *
 * @author Jiri Koudelka
 * @since 1.0.0
 */
final class LowCodeAutomationTest extends TestRunner {

    // Napište test, který přejde do sekce Pro rodiče -> Návody a formuláře.
    @Test
    void NavodyaFormularetest() {
        browser.headerMenu.goToInstructionsAndFormsForParentSection();
    }

    //Napište test, který přejde do sekce Pro učitelé -> Objednávka pro MŠ/ZŠ
    // a jako objednávanou službu v dolní části obrazovky zvolí Příměstský tábor.
    @Test
    void PrimestskyTaborTest() {
        browser.headerMenu.goToKindergartenAndSchoolSection();
        browser.orderSection.selectSuburbanCampOption();
    }

    //Napište test, který pustupně projde všechny sekce horního veřejného menu.
    @Test
    void PublicMenuItemsTest() {

        asserter.checkPageUrl("https://team8-2022brno.herokuapp.com/kontakt");
        browser.headerMenu.goToHomePage();

        browser.headerMenu.goToInstructionsAndFormsForTeacherSection();
        browser.headerMenu.goToKindergartenAndSchoolSection();
        browser.headerMenu.goToInstructionsAndFormsForParentSection();
        browser.headerMenu.goToCreateApplicationSection();
    }

    //Napište test, který přejde do sekce Pro učitelé
    // -> Objednávka pro MŠ/ZŠ a do políčka pro IČO vyplní IČO organizace czechitas.
    @Test
    void InserticoFieldTest() {
        browser.headerMenu.goToKindergartenAndSchoolSection();
        browser.orderSection.insertICO("12300");
    }

    //Vytvořte si v aplikaci vlastního uživatele, pomocí kterého se budete následně přihlašovat
    // do aplikace. POZOR uživatele vytvořte ručně.
    // Proč nemůžeme uživatele vytvářet pomocí testu?
    // Zamyslete se nad tím, jak by se dali uživatelé vytvářet v testech?

    //Přihlaste se do aplikace pod Vámi nově vytvořeným uživatelem.
    // Klikněte na vytvoření nové přihlášky.
    // Vyberte období programování a nakonec klikněte na vytvoření přihlášky.
    // Výsledkem navigace by měla být obrazovka s formulářem pro založení přihlášky.
    @Test
    void CreateNewApplicationTest() {
        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.insertEmail("kostya@test.cz");
        browser.loginSection.insertPassword("Test123");
        browser.loginSection.clickLoginButton();
        browser.applicationSection.clickCreateNewApplicationButton();
        browser.applicationSection.selectProgrammingSection();
        browser.applicationSection.clickCreatePythonApplicationButton();
    }
//Assertace
//1. Ověřte, že na úvodní stránce se nachází „dlaždice“ Programování.
//2. Ověřte, že pokud jde uživatel do sekce pro vytváření přihlášky pro rodiče
// (Pro rodiče -> Vytvořit přihlášku) a není přihlášen, je na obrazovce k dispozici tlačítko
// pro registraci.
//3. V aplikaci se přihlaště pod Vámi založeným uživatel a ručně si vytvořte libovolnou
// přihlášku.
//4. Napište test, který provede přihlášení Vámi založeným uživatelem, otevře detail
// první přihlášky v seznamu přihlášek a zkontroluje, že způsob úhrady odpovídá
// způsobu úhrady, který jste zadali při jejím zakládání.

    @Test
    void RegistrationButtonPresenceTest() {
        browser.headerMenu.goToCreateApplicationSection();
        asserter.checkRegistrationButtonPresense();

    }

    @Test
    void ApplicationpaymentTest() {
        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.insertEmail("kostya@test.cz");
        browser.loginSection.insertPassword("Test123");
        browser.loginSection.clickLoginButton();
        browser.applicationSection.openFirstApplicationDetailsPage();
        asserter.applicationDetailAction.checkPaymentMethod("Složenka");
    }

    //Napište test, který přejde do sekce Pro učitelé -> Objednávka pro MŠ/ZŠ, vyplní do pole IČO
    //libovolné existující IČO a v dolní části formuláře se přepne na záložku Škola v přírodě,
    // kde do pole Počet dětí vyplní libovolný počet dětí.
    @Test
    void ICOandCHildrenCountTest() {
        browser.headerMenu.goToKindergartenAndSchoolSection();
        browser.orderSection.insertICO("12300"); //random?
        browser.orderSection.selectSchoolInNatureOption();
        browser.orderSection.insertChildrenCount(5); //random?
    }

    //Napište test, který se přihlásí do aplikace, přejde pomocí horního menu do sekce Přihlášky a
    //ověří, že v tabulce přihlášek jsou sloupce pojmenované Jméno a Kategorie.
    @Test
    void ApplicationpresenceTest() {
        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.insertEmail("kostya@test.cz");
        browser.loginSection.insertPassword("Test123");
        browser.loginSection.clickLoginButton();
        asserter.applicationSection.checkColumnExists("Jméno");
        asserter.applicationSection.checkColumnExists("Kategorie");
    }

    //1. Napište test, který bude plnit následující posloupnost úkonů:
    //a. Přihlaste se do aplikace
    //b. Přejděte pomocí horního menu do sekce Přihlášky
    //c. Klikněte zde na tlačítko Vytvořit novou přihlášku.
    //d. Vyberte období akce programování
    //e. Klikněte na tlačítko Vytvořit přihlášku pro akcí JavaScript a NodeJS.
    //f. Vyplňte pole ve formuláři (Termín, Křestní jméno, Příjmení, Datum narození,
    //Poznámka) pro vytvoření přihlášky (Jako způsob platby zvolte možnost hotově) a na
    //závěr přihlášku vytvořte.
    //g. Ověřte, že nově vytvořená přihláška má Vámi nastavené hodnoty (Termín, Křestní
    //jméno, Příjmení, Datum narození, Poznámka) správně uložen

    @Test
    void AnotherApplicationTest() {
        //Login
        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.insertEmail("kostya@test.cz");
        browser.loginSection.insertPassword("Test123");
        browser.loginSection.clickLoginButton();
        browser.applicationSection.clickCreateNewApplicationButton();
        browser.applicationSection.selectProgrammingSection();
        browser.applicationSection.clickCreatePythonApplicationButton();
        //Application creation
        browser.applicationDetailsSection.selectTerm("02.02. - 06.02.2026");
        browser.applicationDetailsSection.insertStudentFirstName("Kaja");
        browser.applicationDetailsSection.insertStudentLastName("Bozsky");
        browser.applicationDetailsSection.insertBirthdate("01.01.2020");
        browser.applicationDetailsSection.insertNote("test");
        browser.applicationDetailsSection.selectCashPaymentMethod();
        browser.applicationDetailsSection.clickAcceptTermsCheckbox();
        browser.applicationDetailsSection.clickCreateApplicationButton();
        //asertace
        asserter.applicationDetailAction.checkPaymentMethod("Hotově");
        asserter.applicationDetailAction.checkDateOfBirth("01.01.2020");
        asserter.applicationDetailAction.checkFirstName("Kaja");
        asserter.applicationDetailAction.checkLastName("Bozsky");
        asserter.applicationDetailAction.checkNote("test");
    }

@Test
void ErrorMessageBdayTest () {
        browser.loginSection.Login("kostya@test.com", "Test123");
        browser.applicationSection.clickCreateNewApplicationButton();
        browser.applicationSection.selectProgrammingSection();
        browser.applicationSection.clickCreatePythonApplicationButton();
        browser.applicationDetailsSection.selectTerm("02.02. - 06.02.2026");
        browser.applicationDetailsSection.insertStudentFirstName("Kaja");
        browser.applicationDetailsSection.insertStudentLastName("Bozsky");
        browser.applicationDetailsSection.insertBirthdate("00000000");
        browser.applicationDetailsSection.selectCashPaymentMethod();
        browser.applicationDetailsSection.clickAcceptTermsCheckbox();
        browser.applicationDetailsSection.clickCreateApplicationButton();
        asserter.applicationDetailAction.CheckBirthdayValidationError();
}

    //Vytvořte ručně přihlášku, kde jako příjmení žáka uveďte Tester001. (Toto jméno by v rámci
    //testovacích dat mělo být unikátní).

    //3. Napište test, který bude plnit následující posloupnost úkonů:
    //a. Přihlaste se do aplikace
    //b. Přejděte pomocí horního menu do sekce Přihlášky
    //c. Do vyhledávacího pole nad tabulkou přihlášek zadejte příjmení žáka z
    //předcházejícího úkolu
    //d. Pro vyhledanou přihlášku zvolte možnost upravit a nastavte způsob platby na
    //Bankovní převod
    //e. Uložte otevřenou přihlášku
    //f. Opět pomocí vyhledávacího pole nad tabulkou vyhledejte příjmení žáka z
    //předchozího úkolu
    //g. Pro vyhledanou přihlášku otevřete její detail
    //h. Ověřte, že způsob platby je nastaven na Bankovní převod
    //i. Ověřte, že zbývající částka k uhrazení je 1 800 Kč
    //j. Ověřte, že zpráva pro příjemce obsahuje příjmení žáka z předchozího úkolu
    @Test
    void EditApplicationtest() {
        browser.loginSection.Login("kostya@test.cz", "Test123");
        browser.headerMenu.goToApplicationsSection();


    }



@Test
    void AuthentificationPageTest () {
        browser.headerMenu.goToAuthentificationPage();
        asserter.CheckCreateAccountPresense();
        asserter.checkLoginButtonPresense();
        asserter.checkForgottenPasswordPresense();

}

}