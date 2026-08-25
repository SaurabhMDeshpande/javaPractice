import java.util.Arrays;

import org.openqa.selenium.chrome.ChromeOptions;

public class toblockLocationpopus {

	public static void main(String[] args) {
		
		
		
		// unecessary popus will be blocked
		ChromeOptions options = new ChromeOptions() ;
		options. setExperimentalOption("excludeSwitches",
		Arrays.asList("disable-popup-blocking")) ;
		
	}

}
