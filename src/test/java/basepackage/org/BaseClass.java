package basepackage.org;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {

	public static WebDriver driver;
	public static WebDriverWait wait;

	public static void browserLaunch() {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\mahendran\\Documents\\ChromeDriver\\chromedriver-win64\\chromedriver-win64\\ChromeDriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		options.addArguments("--ignore-certificate-errors");
		options.addArguments("--disable-build-check");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	}

	public static void Loadurl(String url) {
		driver.get(url);
	}

	public static void Closebrowser() {
		driver.close();
	}

	public static void waitForVisibility(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public static void waitForClick(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public static String readproperty(String key) throws IOException {

		File file = new File("C:\\Users\\mahendran\\eclipse-workspace\\Token-Malawi\\src\\test\\resources\\resource\\credentials.properties");

		FileInputStream fil = new FileInputStream(file);

		Properties prop = new Properties();
		prop.load(fil);

		String value = prop.getProperty(key);
		return value;
	}

}
