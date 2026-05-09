package hooks;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverManager;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    private static final String SCREENSHOT_DIR = "screenshots/";

    @Before
    public void setUp() {
        // Initialize driver before each scenario
        DriverManager.getDriver();
    }

    /**
     * Runs after each step. If the step FAILED, captures a screenshot and:
     *  1. Saves it to the /screenshots folder as physical evidence.
     *  2. Embeds it into the Allure report for visual traceability.
     */
    @AfterStep
    public void captureScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            // Embed into Allure report
            Allure.addAttachment(
                "Failure Screenshot - " + scenario.getName(),
                new ByteArrayInputStream(screenshot)
            );

            // Save to disk under /screenshots
            saveScreenshotToDisk(screenshot, scenario.getName());
        }
    }

    @io.cucumber.java.After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    private void saveScreenshotToDisk(byte[] screenshot, String scenarioName) {
        new File(SCREENSHOT_DIR).mkdirs();
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String safeName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
        String path = SCREENSHOT_DIR + safeName + "_" + timestamp + ".png";

        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(screenshot);
        } catch (IOException e) {
            System.err.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
