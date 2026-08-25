import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//click on any link
		driver.get("https://google.com");
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String projectPath = System.getProperty("user.dir");
		FileUtils.copyFile(src,new File(projectPath+ "/dependentfiles/screenshot.png"));

	}

}
