import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ssl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// to set behaviour for browsers
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		// ask security team
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("ipaddress:4444");
		options.setCapability("proxy",proxy);
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.expired.badssl.com");
		System.out.println(driver.getTitle());
		

	}

}
