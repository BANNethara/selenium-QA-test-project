import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class TextBoxes {

        public static void main(String[] args) {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Asus\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//navigate to the health app
            WebDriver driver = new ChromeDriver();
            driver.get("https://health-app-kohl.vercel.app/");
            //driver.findElement(By.id(":r70:-form-item")).sendKeys("niseninethara25@gamil.com");
            driver.quit();

//Fill  Text Box
                driver.findElement(By.id(":Rl9uja:-form-item")).sendKeys("Niseni ");

                driver.findElement(By.name("email")).sendKeys("niseninethara25@gmail.com");

                driver.findElement(By.id(":R159uja:-form-item")).sendKeys("0718452131");


        }
}
