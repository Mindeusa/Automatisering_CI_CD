package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import static org.junit.Assert.assertTrue; //Ändrat till JUnit 4 assert

public class RegistrationSteps {
    WebDriver driver;
    WebDriverWait wait; //För att vänta på element

    //--- BAKGRUND ---

    @Given("att jag befinner mig på registreringssidan")
    public void att_jag_befinner_mig_pa_registreringssidan() throws InterruptedException { // Notera 'throws InterruptedException'
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("C:\\Users\\Minde\\Downloads\\Register Basketball\\Register.html");
    }

    // --- WHEN STEG ---

    @When("jag fyller i alla obligatoriska fält med giltiga uppgifter")
    public void jag_fyller_i_alla_obligatoriska_falt_med_giltiga_uppgifter(){
        driver.findElement(By.id("dp")).sendKeys("01/01/1990");
        driver.findElement(By.id("dp")).sendKeys(Keys.ENTER); //För att stänga datumväljare

        driver.findElement(By.id("member_firstname")).sendKeys("Kalle");
        driver.findElement(By.id("member_lastname")).sendKeys("Anka");
        driver.findElement(By.id("member_emailaddress")).sendKeys("kalle.anka12345@example.com");
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys("kalle.anka12345@example.com");
    }

    @When("jag fyller i alla obligatoriska fält förutom efternamn")
    public void jag_fyller_i_alla_obligatoriska_falt_forutom_efternamn() {
        driver.findElement(By.id("dp")).sendKeys("01/01/1990");
        driver.findElement(By.id("dp")).sendKeys(Keys.ENTER);

        driver.findElement(By.id("member_firstname")).sendKeys("Kalle");

        // --- FIXEN FÖR EFTERNAMN ---
        // Vi klickar i fältet, skriver ett mellanslag, och trycker sen på Backspace för att tömma det helt.
        // Detta tvingar webbsidan att köra sin inbyggda felkontroll direkt!
        WebElement lastNameField = driver.findElement(By.id("member_lastname"));
        lastNameField.sendKeys(" ");
        lastNameField.sendKeys(Keys.BACK_SPACE);
        lastNameField.sendKeys(Keys.TAB); // Trycker Tab för att hoppa ur fältet så varningen ploppar upp

        driver.findElement(By.id("member_emailaddress")).sendKeys("kalle.anka12345@example.com");
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys("kalle.anka12345@example.com");
    }

    @When("jag anger ett giltigt lösenord i båda lösenordsfälten")
    public void jag_anger_ett_giltigt_losenord_i_bada_losenordsfalten() {
        driver.findElement(By.id("signupunlicenced_password")).sendKeys("StarktLosenord123!");
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys("StarktLosenord123!");
    }

    @When("jag anger två olika lösenord i lösenordsfälten")
    public void jag_anger_tva_olika_losenord_i_losenordsfalten() {
        driver.findElement(By.id("signupunlicenced_password")).sendKeys("StarktLosenord123!");
        // Kortade ner detta lösenord så det är under 20 tecken, men inte matchar
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys("FelPass123!");
    }

    @When("jag godkänner {string} samt övriga obligatoriska rutor")
    public void jag_godkanner_samt_ovriga_obligatoriska_rutor(String terms) {
        //Enligt källkoden är detta label-ID:na för de tre första checkboxes (Terms, Age, Marketing)
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click(); // Terms
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click(); // Age
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click(); // Ethics (Kollade källkoden, id:t var annorlunda här)
    }

    @When("jag låter bli att kryssa i {string}")
    public void jag_later_bli_att_kryssa_i(String terms) {
        //Kryssar INTE i Terms ('sign_up_25')
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click(); // Age
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click(); // Ethics
    }

    @When("jag klickar på {string}")
    public void jag_klickar_pa(String buttonText) {
        // Letar efter knappen som heter CONFIRM AND JOIN och klickar på den
        driver.findElement(By.cssSelector("input[value='CONFIRM AND JOIN']")).click();
    }

    // --- THEN STEG (här sker verifiering/JUnit Assert) ---

    @Then("ska ett nytt konto skapas framgångsrikt")
    public void ska_ett_nytt_konto_skapas_framgangsrikt() {
        boolean isSuccessPage = wait.until(ExpectedConditions.urlContains("Success"));
        assertTrue("Kontot skapades inte! Blev inte skickad till Success-sidan.", isSuccessPage);

        //för felsökning
        // driver.quit();
    }

    @Then("ska ett felmeddelande för saknat efternamn visas")
    public void ska_ett_felmeddelande_for_saknat_efternamn_visas() {
        // Letar efter fel-span:en
        By surnameErrorLocator = By.cssSelector("span[data-valmsg-for='Surname']");

        // Väntar bara tills elementet finns på skärmen
        WebElement errorMessage = wait.until(ExpectedConditions.presenceOfElementLocated(surnameErrorLocator));

        System.out.println("Hittad feltext för Efternamn: '" + errorMessage.getText() + "'");

        // Godkänner om texten innehåller 'Last Name is required'
        assertTrue("Felmeddelandet för saknat efternamn syntes inte!", errorMessage.getText().contains("Last Name is required"));

        // driver.quit();
    }

    @Then("ska ett felmeddelande visas om att lösenorden inte matchar")
    public void ska_ett_felmeddelande_visas_om_att_losenorden_inte_matchar() {
        // Letar upp span-elementet för lösenordsbekräftelsen
        WebElement errorMessage = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("span[data-valmsg-for='ConfirmPassword']")));

        // Skriver ut texten i konsolen så man kan se EXAKT vad sidan spottar ur sig!
        System.out.println("Hittad feltext för Lösenord: '" + errorMessage.getText() + "'");

        // Vi kontrollerar att felmeddelandet faktiskt syns (det är inte en tom sträng)
        assertTrue("Felmeddelandet för lösenordet var tomt/syntes inte!", errorMessage.getText().length() > 0);

        // driver.quit();
    }

    @Then("ska ett felmeddelande visas om att jag måste godkänna villkoren")
    public void ska_ett_felmeddelande_visas_om_att_jag_maste_godkanna_villkoren() {
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-valmsg-for='TermsAccept']")));
        assertTrue("Felmeddelandet för terms and conditions syntes inte!", errorMessage.isDisplayed());
        //driver.quit();
    }
}

