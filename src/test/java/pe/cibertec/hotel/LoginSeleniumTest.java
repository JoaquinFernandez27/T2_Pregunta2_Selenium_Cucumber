package pe.cibertec.hotel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class LoginSeleniumTest {

    public WebDriver configurarNavegador() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String ruta = new File("src/test/resources/login_acmebank.html")
                .toURI().toString();

        driver.get(ruta);

        return driver;
    }
}