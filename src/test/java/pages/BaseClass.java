package pages;

import java.io.IOException;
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
import utility.Artifact_Screenshot;
import utility.Artifact_Trace;
import utility.Artifact_Video;

public class BaseClass {

	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;

	@BeforeMethod

	public void Launch() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch();
		browsercontext = browser.newContext(new Browser.NewContextOptions().setRecordVideoDir(Path.of("./TestVideos"))
				.setRecordVideoSize(1280, 720));

		// Start Trace
		browsercontext.tracing()
				.start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));

		page = browsercontext.newPage();
	}

	@AfterMethod
	public void Screen(ITestResult result) throws IOException {

		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));

		String Filename = result.getTestClass().getRealClass().getSimpleName() + "_"
				+ result.getMethod().getMethodName() + "_" + timestamp;

		// screenshot name
		String ScreenshotPath = "./Screenshots/"+ Filename + ".png";

		// trace file name
		String TracePath = "./TraceViewerFiles/"+Filename + ".zip";

		// video file name
		String VideoPath = "./TestVideos/" + Filename + ".webm";

		if (result.getStatus() == ITestResult.FAILURE) {
			
			Artifact_Screenshot.screenshot(page, ScreenshotPath);
			
			Artifact_Trace.TraceViewer(browsercontext, TracePath);
			
			Artifact_Video.video(page, browsercontext, VideoPath);
			}		
	
		browser.close();
		playwright.close();
	}
}

