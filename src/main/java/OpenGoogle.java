
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenGoogle {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Asus\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//navigate to the health app
        WebDriver driver = new ChromeDriver();
        driver.get("https://health-app-kohl.vercel.app/");
        //driver.findElement(By.id(":r70:-form-item")).sendKeys("niseninethara25@gamil.com");
        driver.quit();
    }

}