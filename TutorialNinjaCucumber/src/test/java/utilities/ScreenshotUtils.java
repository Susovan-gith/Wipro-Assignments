package utilities;

import java.io.File;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static void captureScreenshot(WebDriver driver, String screenshotName) {

        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File destination = new File("screenshots/" + screenshotName + ".png");
            destination.getParentFile().mkdirs();

            Files.copy(source.toPath(), destination.toPath());

        } catch (Exception e) {
            System.out.println("Screenshot error: " + e.getMessage());
        }
    }
}