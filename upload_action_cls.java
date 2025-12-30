package keyboardactions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class upload_action_cls {
    public static void main(String[] args) throws AWTException, InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/upload");

        // CLICK upload button to open File Explorer
        driver.findElement(By.id("file-upload")).click();

        // Correct file path (Windows)
        StringSelection file = new StringSelection(
            "C:\\Users\\Sai Murali\\OneDrive\\Desktop\\Anantharapu saimurali.pdf"
        );

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(file, null);

        Robot r = new Robot();
        Thread.sleep(2000);

        // CTRL + V
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);

        // ENTER
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
    }
}
