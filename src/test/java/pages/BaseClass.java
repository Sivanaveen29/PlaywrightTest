package pages;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

public class BaseClass {
	

	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;
	
@BeforeMethod

	public void Launch() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch();
		browsercontext = browser.newContext(
	            new Browser.NewContextOptions()
	                    .setRecordVideoDir(Path.of("./TestVideos"))
	                    .setRecordVideoSize(1280, 720));

	    // Start Trace
		browsercontext.tracing().start(
	            new Tracing.StartOptions()
	                    .setScreenshots(true)
	                    .setSnapshots(true)
	                    .setSources(true));
	    
		page = browsercontext.newPage();
	}
	
@AfterMethod
	public void Screen(ITestResult result) throws IOException
	{
	
	String timestamp = LocalDateTime.now()
	        .format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));
	
	//videos file save
	String videoName =result.getTestClass().getRealClass().getSimpleName()+ "_"
								+ result.getMethod().getMethodName()+ "_"
								+ timestamp + ".webm";
	
	//screenshot save
	String ScreenshotfileName = result.getTestClass().getRealClass().getSimpleName()+ "_" + 
						result.getMethod().getMethodName()+ "_" + 
						timestamp + ".png";
	
	//trace file save
	String TracefileName = result.getTestClass().getRealClass().getSimpleName()+ "_" + 
			result.getMethod().getMethodName()+ "_" + 
			timestamp+ ".zip";
	
	    if(result.getStatus() == ITestResult.FAILURE) {
	    	
	    	try {
	            page.screenshot(
	                new Page.ScreenshotOptions()
	                    .setPath(Path.of("./Screenshots/" + ScreenshotfileName)).setFullPage(true));

	            System.out.println("Screenshot captured");

	        } catch (Exception e) {
	        	System.out.println("Unable to Screenshot files");
	            e.printStackTrace();
	        }

	        try {
	            browsercontext.tracing().stop(new Tracing.StopOptions()
	    				.setPath(Path.of("./TraceViewerFiles/" +TracefileName)));

	        } catch (Exception e) {
	        	System.out.println("Unable to save trace files");
	            e.printStackTrace();
	        }
	    }
	 
	    
	    browsercontext.close();
		Path oldPath = page.video().path();
		Files.move(oldPath,Path.of("./TestVideos/" + videoName));
		
		playwright.close();
		   
	}	
	
	

}
