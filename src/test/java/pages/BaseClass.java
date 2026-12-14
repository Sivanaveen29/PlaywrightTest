package pages;

import java.nio.file.Path;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseClass {
	

	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;
	
@BeforeMethod

	public void Launch() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch();
		browsercontext = browser.newContext();
		page = browsercontext.newPage();
	}
	
@AfterMethod
	public void Screen(ITestResult result)
	{
	
	String fileName =
		    result.getTestClass().getRealClass().getSimpleName()+ "_" + 
		    result.getMethod().getMethodName()+ "_" + 
		    System.currentTimeMillis()+ ".png";
	
	    if(result.getStatus() == ITestResult.FAILURE) {

	        try {
	            page.screenshot(
	                new Page.ScreenshotOptions()
	                    .setPath(Path.of("./Screenshots/" + fileName)).setFullPage(true));

	            System.out.println("Screenshot captured");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}	
	
	

}
