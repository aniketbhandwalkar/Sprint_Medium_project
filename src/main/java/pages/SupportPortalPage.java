package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for DemoQA WebTables (mock for Customer Support Portal).
 *
 * Field Mapping:
 *   - firstName / lastName  → Ticket Submitter Name
 *   - email                 → Contact Email
 *   - age                   → Priority (1=Low, 2=Medium, 3=High)
 *   - department            → Category
 *   - salary                → Ticket ID
 */
public class SupportPortalPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ────────────────────────────────────────────────────────────

    private final By addButton         = By.id("addNewRecordButton");
    private final By firstNameField    = By.id("firstName");
    private final By lastNameField     = By.id("lastName");
    private final By emailField        = By.id("userEmail");
    private final By ageField          = By.id("age");          // mapped → Priority
    private final By salaryField       = By.id("salary");       // mapped → Ticket ID
    private final By departmentField   = By.id("department");   // mapped → Category
    private final By submitButton      = By.id("submit");
    private final By formModal         = By.id("registration-form-modal");
    private final By tableBody         = By.tagName("body");
    private final By tableRows         = By.cssSelector(".rt-tbody .rt-tr-group");

    // ── Constructor ─────────────────────────────────────────────────────────

    public SupportPortalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ── Navigation ──────────────────────────────────────────────────────────

    public void navigateTo() {
        driver.get("https://demoqa.com/webtables");
    }

    // ── Actions ─────────────────────────────────────────────────────────────

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void fillTicketForm(String firstName, String lastName, String email,
                                String age, String department, String salary) {
        clearAndType(firstNameField, firstName);
        clearAndType(lastNameField, lastName);
        clearAndType(emailField, email);
        clearAndType(ageField, age);           // Priority
        clearAndType(departmentField, department);
        clearAndType(salaryField, salary);     // Ticket ID
    }

    public void submitForm() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    // ── Verifications ────────────────────────────────────────────────────────

    /**
     * Verifies that a ticket row with the given email exists in the table.
     * Uses a broader body locator + Thread.sleep to handle React DOM rebuild.
     */
    public boolean isTicketPresentByEmail(String email) {
        try {
            Thread.sleep(1000); // Allow React JS animation to complete
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Fallback: read entire body text to survive React DOM rebuilds
        String pageBody = driver.findElement(tableBody).getText();
        return pageBody.contains(email);
    }

    /**
     * Checks whether the form modal is still visible after submission.
     * If form stays open, it means HTML5 / server validation rejected the input.
     */
    public boolean isFormStillOpen() {
        try {
            return driver.findElement(formModal).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private void clearAndType(By locator, String value) {
        if (value == null || value.isEmpty()) return;
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
    }
}
