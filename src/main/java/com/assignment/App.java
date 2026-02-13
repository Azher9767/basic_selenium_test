import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class App {
    public static void main(String[] args) {

        // Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            // Open Wikipedia
            driver.get("https://www.wikipedia.org");

            // Validate title
            String title = driver.getTitle();
            if (title.contains("Wikipedia")) {
                System.out.println("Title validation passed");
            } else {
                System.out.println("Title validation failed");
            }

            // Take screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File("homepage.png");

            FileUtils.copyFile(screenshot, destination);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}
