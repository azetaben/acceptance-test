package com.saucedemo.steps;

import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

public class LighthousePerformanceSteps {
    private WebDriver driver = WebDrv.getInstance().getWebDriver();
    private double performanceScore;

    @Given("I navigate to url {string}")
    public void i_navigate_to_url(String url) {
        System.setProperty("webdriver.chrome.driver", "chromedriver/win/chromedriver.exe"); // Update with your ChromeDriver path
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(url);
    }

    @When("I run Lighthouse audit for {string}")
    public void i_run_lighthouse_audit_for(String url) {
        try {
            // Specify the full path to the Lighthouse executable
            String lighthousePath = "C:\\Users\\benaz\\AppData\\Roaming\\npm\\lighthouse.cmd"; // Update with your actual path
            ProcessBuilder processBuilder = new ProcessBuilder(lighthousePath, url, "--quiet", "--chrome-flags='--headless'", "--output=json", "--output-path=./lighthouse-report.json");
            processBuilder.redirectErrorStream(true);
            Process process = processBuilder.start();

            // Read the output from the command
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            // Wait for the process to complete
            int exitCode = process.waitFor();
            System.out.println("Lighthouse audit completed with exit code: " + exitCode);

            // Parse the Lighthouse report to get the performance score
            performanceScore = parseLighthouseReport();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }


    @Then("the performance score should be above {double}")
    public void the_performance_score_should_be_above(double threshold) {
        Assert.assertTrue(performanceScore > threshold, "Performance score is below the threshold: " + performanceScore);
    }

    private double parseLighthouseReport() {
        try {
            // Read the JSON report file
            String content = new String(Files.readAllBytes(Paths.get("./lighthouse-report.json")));

            // Parse the JSON content
            JSONObject jsonReport = new JSONObject(content);

            // Return the performance score
            return jsonReport
                    .getJSONObject("categories")
                    .getJSONObject("performance")
                    .getDouble("score");
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0; // Return 0.0 in case of an error
        }
    }

    @And("I login as performance glitch user {string} and {string}")
    public void iLoginAsPerformanceGlitchUserAnd(String username, String password) {
        WebDrv.getInstance().getWebDriver().findElement(By.id("user-name")).sendKeys(username);
        WebDrv.getInstance().getWebDriver().findElement(By.id("password")).sendKeys(password);
        WebDrv.getInstance().getWebDriver().findElement(By.id("login-button")).click();

    }

}
