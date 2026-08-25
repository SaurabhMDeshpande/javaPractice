package BrokenLinks;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class brokenlink {

	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
			WebDriver driver = new ChromeDriver();
			driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			List<WebElement> links= driver.findElements(By.cssSelector("li[class='gf-li'] a"));
			SoftAssert sa = new SoftAssert();
			for (WebElement Link: links) {
				
				
				String url = Link.getAttribute("href");
				
				// open connection in url class 
				HttpURLConnection conn = (HttpURLConnection)new URI(url).toURL().openConnection();
				conn.setRequestMethod("HEAD");
				conn.connect();
				int respCode = conn.getResponseCode();
				
				
				System.out.println(respCode);
				sa.assertTrue(respCode<400,"link with text "+Link.getText()+"is broken "+respCode);
				
				
				
			}
			sa.assertAll();

	}

}
