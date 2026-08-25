import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeOptions;

public class setdownloaddirectory {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		// prode path below
		prefs.put("download.default_directory", "/directory/path");
		options.setExperimentalOption("prefs", prefs);

	}

}
