Feature: Registrering av ny användare på Basketball England
  För att kunna ta del av plattformen
  Som en ny användare
  Vill jag kunna skapa ett konto

  Background:
    Given att jag befinner mig på registreringssidan

  Scenario: Skapa användare - allt går som förväntat och ett konto skapas
    When jag fyller i alla obligatoriska fält med giltiga uppgifter
    And jag anger ett giltigt lösenord i båda lösenordsfälten
    And jag godkänner "Terms and Conditions" samt övriga obligatoriska rutor
    And jag klickar på "Confirm and Join"
    Then ska ett nytt konto skapas framgångsrikt

  Scenario: Skapa användare - efternamn saknas
    When jag fyller i alla obligatoriska fält förutom efternamn
    And jag godkänner "Terms and Conditions" samt övriga obligatoriska rutor
    And jag klickar på "Confirm and Join"
    Then ska ett felmeddelande för saknat efternamn visas

  Scenario: Skapa användare - lösenord matchar inte
    When jag fyller i alla obligatoriska fält med giltiga uppgifter
    But jag anger två olika lösenord i lösenordsfälten
    And jag godkänner "Terms and Conditions" samt övriga obligatoriska rutor
    And jag klickar på "Confirm and Join"
    Then ska ett felmeddelande visas om att lösenorden inte matchar

  Scenario: Skapa användare - terms and conditions är inte godkänt
    When jag fyller i alla obligatoriska fält med giltiga uppgifter
    And jag anger ett giltigt lösenord i båda lösenordsfälten
    But jag låter bli att kryssa i "Terms and Conditions"
    And jag klickar på "Confirm and Join"
    Then ska ett felmeddelande visas om att jag måste godkänna villkoren