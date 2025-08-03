import com.google.common.annotations.VisibleForTesting;


import net.bytebuddy.asm.Advice;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class OpenGoogleTest {


public void googleTest() {
WebDriver driver = new ChromeDriver();
driver.get("https://health-app-kohl.vercel.app/");

   // driver.findElement(By.id(":r70:-form-item")).sendKeys("niseninethara25@gamil.com");
  //driver.quit();

}
}

