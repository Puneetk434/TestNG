
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Annotation_parallel_testing {
@Test
	public void demo() {
		// TODO Auto-generated method stub
	WebDriver driver=new ChromeDriver();
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kanav\\Downloads\\chrlauncher-win64-stable-codecs-sync");
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}
@AfterMethod
public void demo1() {
	WebDriver driver = new EdgeDriver(); 
	System.setProperty("webdriver.Edge.driver","C:\\Users\\Kanav\\Downloads\\edgedriver_win64");
	driver.get("https://demoblaze.com/");
}
@BeforeMethod
public void demo2() {
	WebDriver driver=new FirefoxDriver();
	System.setProperty("webdriver.gecko.driver", "C:\\Users\\Kanav\\Downloads\\geckodriver-v0.36.0-win-aarch64");
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
}
}
